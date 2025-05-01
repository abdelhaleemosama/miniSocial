package App;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import ejbs.Group;
import ejbs.GroupJoinRequest;
import ejbs.RequestState;
import ejbs.Role;
import ejbs.User;

@Stateless
public class GroupService {

	@PersistenceContext(unitName = "hello")
	private EntityManager em;
	
	public Group createPost(Group group, Long creatorId) {
		User user = em.find(User.class, creatorId);
		if (user == null) {
			 throw new IllegalArgumentException("Invalid User!");
		}
		if (user.getRole() != Role.Admin) {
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
	
	public GroupJoinRequest requestToJoin(Long userId, Long groupId) {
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
		
		return request;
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
		
	}
	
	public List<GroupJoinRequest> getPendingRequests(Long groupId) {
		Group group = em.find(Group.class, groupId);
		if (group == null) {
			 throw new IllegalArgumentException("Invalid Group!");
		}
		List <GroupJoinRequest> requests = List.copyOf(group.getJoinRequests());
		List<GroupJoinRequest> pendinGroupJoinRequests = new ArrayList<>();
		requests.forEach(req -> {
			if (req.getStatus() == RequestState.Pending) {
				pendinGroupJoinRequests.add(req);
			}
		});
		return pendinGroupJoinRequests;
	}
	
	public List<Group> getUserGroups(Long userId) {
		User user = em.find(User.class, userId);
		if (user == null) {
			 throw new IllegalArgumentException("Invalid User!");
		}
		return List.copyOf(user.getGroups());
	}
	
	
	public GroupJoinRequest respondToJoinRequest(Long requestId, boolean approve) {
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
			
		} else {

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
	public void deleteGroup(Long groupId) {
		Group group = em.find(Group.class, groupId);
		if (group == null) {
			 throw new IllegalArgumentException("Invalid Group!");
		}
		
		em.remove(group);
	}
}
