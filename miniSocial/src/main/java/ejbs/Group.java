package ejbs;

import java.util.Set;

import javax.persistence.Entity;

import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;


//joinRequests (GroupJoinRequest)


@Entity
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

    @OneToMany(mappedBy = "group")
    private Set<Post> posts;
    
    @ManyToMany
    @JoinTable(
        name = "GroupXAdmin",
        joinColumns = @JoinColumn(name = "groupId"),
        inverseJoinColumns = @JoinColumn(name = "adminId")
    )
    private Set<User> admins;

    // Members of the group
    @ManyToMany
    @JoinTable(
        name = "GroupXUser",
        joinColumns = @JoinColumn(name = "groupId"),
        inverseJoinColumns = @JoinColumn(name = "userId")
    )
    private Set<User> members;
    
    private Boolean isOpen;
    @OneToMany(mappedBy = "group")
    private Set<GroupJoinRequest> joinRequests;
    
   
	public Group() {};
    public Group(String name,String description, User creator) {
        this.name = name;
        this.description = description;
        this.adminCreator = creator;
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
}
