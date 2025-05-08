package org.example.minisocial.ejbs;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.*;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;




@Entity
@Table(name = "user_groups")
public class Group {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	@NotNull
    private String name;
	@Size(max=1000)
    private String description;
    
    @NotNull
    @ManyToOne
    @JoinColumn(name = "creatorId")
    private User adminCreator;

    @OneToMany(mappedBy = "group", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Post> posts = new HashSet<>();
    
    @ManyToMany
    @JoinTable(
        name = "GroupXAdmin",
        joinColumns = @JoinColumn(name = "groupId"),
        inverseJoinColumns = @JoinColumn(name = "adminId")
    )
    private Set<User> admins = new HashSet<>();

    @ManyToMany
    @JoinTable(
        name = "GroupXUser",
        joinColumns = @JoinColumn(name = "groupId"),
        inverseJoinColumns = @JoinColumn(name = "userId")
    )
    private Set<User> members = new HashSet<>();
    
    private Boolean isOpen;

    @OneToMany(mappedBy = "group", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<GroupJoinRequest> joinRequests = new HashSet<>();
    
   
	public Group() {}
    public Group(String name,String description, User creator, Boolean isOpen) {
        this.name = name;
        this.description = description;
        this.adminCreator = creator;
		this.isOpen = isOpen;

    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    
    public void setAdminCreator(User adminCreator) {
		this.adminCreator = adminCreator;
	}
    public User getAdminCreator() {
    	return adminCreator;
    }
    
    public Set<User> getMembers() {
        return members;
    }

    public void setMembers(Set<User> members) {
        this.members = members;
    }
	public Set<Post> getPosts() {
		return posts;
	}
	public void setPosts(Set<Post> posts) {
		this.posts = posts;
	}
	public Boolean getIsOpen() {
		return isOpen;
	}
	public void setIsOpen(Boolean isOpen) {
		this.isOpen = isOpen;
	}
	 public Set<User> getAdmins() {
			return admins;
		}
		public void setAdmins(Set<User> admins) {
			this.admins = admins;
		}
		public Set<GroupJoinRequest> getJoinRequests() {
			return joinRequests;
		}
		public void setJoinRequests(Set<GroupJoinRequest> joinRequests) {
			this.joinRequests = joinRequests;
		}
		
		

	    public void addAdmin(User user) {
	        admins.add(user);
	    }

	    public void removeAdmin(User user) {
	        admins.remove(user);
	    }

	    public void addMember(User user) {
	        members.add(user);
	    }

	    public void removeMember(User user) {
	        members.remove(user);
	    }

		public GroupDto toDto(){
			Set<String> adminNames = new HashSet<>();
			for(User user : admins){
				adminNames.add(user.getName());
			}
			Set<String> memberNames = new HashSet<>();
			for(User user : members){
				memberNames.add(user.getName());
			}
			return new GroupDto(id,name, adminNames,memberNames,isOpen);
		}
}
