package org.example.minisocial.ejbs;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "users")
@NamedQueries({
	@NamedQuery(name = "findByEmail",query = " SELECT u FROM User u WHERE u.email = :email"),
	@NamedQuery(name = "findByEmailAndPassword",query = " SELECT u FROM User u WHERE u.email = :email AND u.password = :password"),
	@NamedQuery(name = "searchUsers",query = " SELECT u FROM User u WHERE LOWER(u.email) LIKE :searchKeyWoard OR LOWER(u.name) LIKE :searchKeyWoard")
})
public class User {
	
	
//Password constraints
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
    private String name;
    private String bio;
    @NotNull
    private String email;
    @NotNull
    private String password;
    @NotNull
    private Role role;
    
    @ManyToMany
    private Set<Group> groups = new HashSet<>();

    @ManyToMany(mappedBy = "admins")
    private Set<Group> adminOfGroups = new HashSet<>();
    
    
	@OneToMany(mappedBy = "author")
    private Set<Post> posts;
	
    @OneToMany(mappedBy = "recipient")
    private Set<Notification> notifications;
    
    @OneToMany(mappedBy = "user")
    private Set<ActivityLog> activityLogs;
    
    @ManyToMany
    @JoinTable(
        name = "user_friends",
        joinColumns = @JoinColumn(name = "userId"),
        inverseJoinColumns = @JoinColumn(name = "friendId")
    )
    private Set<User> friends = new HashSet<>();
    
    //@ManyToMany(mappedBy = "friends")
    //private Set<User> friendOf;
    
    
    //Friend Requests>|???
    @OneToMany(mappedBy = "receiver")
    private Set<FriendRequest> requests;
    
	public User() {};
	public User (String name, String email, String password, Role role, String bio ) {
		this.bio = bio;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
		
	}
	public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
	public Set<User> getFriends() {
		return friends;
	}
	public void setFriends(Set<User> friends) {
		this.friends = friends;
	}
	public Set<Post> getPosts() {
		return posts;
	}
	public void setPosts(Set<Post> posts) {
		this.posts = posts;
	}
	public Set<Notification> getNotifications() {
		return notifications;
	}
	public void setNotifications(Set<Notification> notifications) {
		this.notifications = notifications;
	}
	public Set<ActivityLog> getActivityLogs() {
		return activityLogs;
	}
	public void setActivityLogs(Set<ActivityLog> activityLogs) {
		this.activityLogs = activityLogs;
	}
//	public void setFriendOf(Set<User> friends) {
//		this.friendOf = friends;
//	}
//	public Set<User> getFriendOf() {
//		return friendOf;
//	}
	public Set<FriendRequest> getRequests() {
		return requests;
	}
	public void setRequests(Set<FriendRequest> requests) {
		this.requests = requests;
	}

	public Set<Group> getGroups() {
		return groups;
	}
	public void setGroups(Set<Group> groups) {
		this.groups = groups;
	}
	public Set<Group> getAdminOfGroups() {
		return adminOfGroups;
	}
	public void setAdminOfGroups(Set<Group> adminOfGroups) {
		this.adminOfGroups = adminOfGroups;
	}
	
	
	public void addNotification(Notification e) {
		 notifications.add(e);
	}
	public void removeNotification(Object o) {
		 notifications.remove(o);
	}
	public void addFriend(User user) {
        friends.add(user);
        user.getFriends().add(this);
    }

    public void removeFriend(User user) {
        friends.remove(user);
        user.getFriends().remove(this);
    }
	public void addGroup(Group e) {
		adminOfGroups.add(e);
	}
	public void addPost(Post e) {
		 posts.add(e);
	}
	
	public void addActivityLog(ActivityLog e) {
		 activityLogs.add(e);
	}
	public void addFriendRequest(FriendRequest e) {
		 requests.add(e);
	}

	public UserDto toUserDto() {
		return new UserDto(name,bio,email,password,role);
	}
}
