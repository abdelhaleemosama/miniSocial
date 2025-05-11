package org.example.minisocial.services;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.persistence.*;

import org.example.minisocial.ejbs.*;

@Stateless
public class GroupService {

	@PersistenceContext(unitName = "hello")
	private EntityManager em;

	@EJB
	private NotificationService notificationService;
	@EJB
	private UserService userService;

	@EJB
	private ActivityLogService activityLogService;

	public List<Group> getGroups() {
		List<Group> groups = new ArrayList<>();
		em.createQuery("select g from Group g", Group.class);
		groups.addAll(em.createQuery("select g from Group g", Group.class).getResultList());

		return groups;
	}

	public List<GroupDto> getAllGroupDtos() {

		TypedQuery<Group> query= em.createQuery("SELECT DISTINCT g FROM Group g " +
												"LEFT JOIN FETCH g.admins " +
												"LEFT JOIN FETCH g.members", Group.class);

		List<Group> groups = query.getResultList();

		List<GroupDto> dtos = new ArrayList<>();
		for (Group group : groups) {
			Set<String> members = new HashSet<>();
			Set<String> admins = new HashSet<>();
			for (User member : group.getMembers()) {
				members.add(member.getName());
			}

			for (User admin : group.getAdmins()) {
				admins.add(admin.getName());
			}
			dtos.add(new GroupDto(
					group.getId(),group.getName(),admins,members,group.getIsOpen()
			));
		}

		System.out.println(dtos.size());
		System.out.println(dtos);
		return dtos;
	}


	public Group createGroup(Group group, Long creatorId) {
		User user = em.find(User.class, creatorId);
		if (user == null) {
			 throw new IllegalArgumentException("Invalid User!");
		}
		if (user.getRole() != Role.ADMIN) {
			 throw new IllegalArgumentException("Unauthorized User!");
		}
		group.setAdminCreator(user);
		group.addAdmin(user);
		group.addMember(user);
		user.addGroup(group);
		em.persist(user);
		em.persist(group);
        return group;
	}
	
	public GroupJoinRequestDto requestToJoin(Long userId, Long groupId) {
		User user = em.find(User.class, userId);
		if (user == null) {
			 throw new IllegalArgumentException("Invalid User!");
		}
		Group group = em.find(Group.class, groupId);
		if (group == null) {
			 throw new IllegalArgumentException("Invalid Group!");
		}
		
		if(group.getIsOpen()) {
			group.addMember(user);
			user.addGroup(group);
			em.merge(user);
			em.merge(group);
			return null;
		}
		
		GroupJoinRequest request = new GroupJoinRequest(user, group);
		em.persist(request);
		notificationService.notifyGroupJoin(group.getAdminCreator().getId(),groupId,userId);
		activityLogService.logActivity(userId,"Get pending", "Get Pending group join requests");
		return request.toDto();
	}
	
	public void leaveGroup (Long userId, Long groupId) {
		User user = em.find(User.class, userId);
		if (user == null) {
			 throw new IllegalArgumentException("Invalid User!");
		}
		Group group = em.find(Group.class, groupId);
		if (group == null) {
			 throw new IllegalArgumentException("Invalid Group!");
		}
		
		if(group.getAdmins().contains(user) && group.getAdmins().size() == 1) {
			throw new IllegalArgumentException("Invalid Action!");
		}
		
		user.getGroups().remove(group);
		group.removeMember(user);
		if (group.getAdmins().contains(user)) {
			group.removeAdmin(user);
		}
		
		em.merge(group);
		em.merge(user);
		notificationService.notifyGroupLeave(userId,groupId);
	}
	
	public List<GroupJoinRequestDto> getPendingRequests(Long groupId) {
		Group group = em.find(Group.class, groupId);
		if (group == null) {
			 throw new IllegalArgumentException("Invalid Group!");
		}
		List <GroupJoinRequest> requests = List.copyOf(group.getJoinRequests());
		List<GroupJoinRequestDto> pendinGroupJoinRequests = new ArrayList<>();
		requests.forEach(req -> {
			if (req.getStatus() == RequestState.Pending) {
				pendinGroupJoinRequests.add(req.toDto());
			}
		});

		return pendinGroupJoinRequests;
	}

	public List<GroupDto> getUserGroupDtos(Long userId) {
		List<Group> groups = em.createQuery(
						"SELECT DISTINCT g FROM Group g " +
						"LEFT JOIN FETCH g.admins " +
						"LEFT JOIN FETCH g.members " +
						"WHERE :user MEMBER OF g.members", Group.class)
				.setParameter("user", em.getReference(User.class, userId))
				.getResultList();

		List<GroupDto> dtos = new ArrayList<>();
		for (Group group : groups) {
			Set<String> members = group.getMembers().stream().map(User::getName).collect(Collectors.toSet());
			Set<String> admins = group.getAdmins().stream().map(User::getName).collect(Collectors.toSet());

			dtos.add(new GroupDto(group.getId(), group.getName(), admins, members, group.getIsOpen()));
		}
		return dtos;
	}

	
	
	public GroupJoinRequestDto respondToJoinRequest(Long requestId, boolean approve) {
		GroupJoinRequest request = em.find(GroupJoinRequest.class, requestId);
		if (request == null || request.getStatus() != RequestState.Pending) {
			 throw new IllegalArgumentException("Invalid Group Join Request!");
		}
		
		if (approve) {
			request.setStatus(RequestState.Accepted);
			
			User acceptedUser = request.getUser();
			Group targetGroup = request.getGroup();
			
			targetGroup.addMember(acceptedUser);
			acceptedUser.addGroup(targetGroup);
			
			
			em.merge(targetGroup);
			em.merge(acceptedUser);
			em.merge(request);
			notificationService.notifyGroupApproval(acceptedUser.getId(),targetGroup.getId());
			return request.toDto();
			
		}
		return null;
	}
	
	public void promoteToAdmin(Long groupId, Long userId) {
		User user = em.find(User.class, userId);
		if (user == null) {
			 throw new IllegalArgumentException("Invalid User!");
		}
		Group group = em.find(Group.class, groupId);
		if (group == null) {
			 throw new IllegalArgumentException("Invalid Group!");
		}
		
		group.addAdmin(user);
		
		em.merge(group);
	}
	public void removeUserFromGroup(Long groupId, Long userId) {
		User user = em.find(User.class, userId);
		if (user == null) {
			 throw new IllegalArgumentException("Invalid User!");
		}
		Group group = em.find(Group.class, groupId);
		if (group == null) {
			 throw new IllegalArgumentException("Invalid Group!");
		}
		
		group.removeAdmin(user);
		group.removeMember(user);
		
		em.merge(group);
	}
	public void removePostFromGroup(Long postId, Long userId) {
		User user = em.find(User.class, userId);
		if (user == null || user.getRole() != Role.ADMIN) {
			throw new IllegalArgumentException("Invalid User!");
		}
		Post post = em.find(Post.class, postId);
		if (post == null) {
			throw new IllegalArgumentException("Invalid Post!");
		}
		Group group = post.getGroup();
		if (group == null) {
			throw new IllegalArgumentException("Invalid Group!");
		}
		group.getPosts().remove(post);

		em.remove(post);
		em.merge(group);
	}

	public void deleteGroup(Long groupId) {
		Group group = em.find(Group.class, groupId);
		if (group == null) {
			 throw new IllegalArgumentException("Invalid Group!");
		}
		for (User user : group.getMembers()) {
			user.getGroups().remove(group);
		}

		for (User admin : group.getAdmins()) {
			admin.getAdminOfGroups().remove(group);
		}
		group.getMembers().clear();
		group.getAdmins().clear();

		em.remove(group);
	}
}
