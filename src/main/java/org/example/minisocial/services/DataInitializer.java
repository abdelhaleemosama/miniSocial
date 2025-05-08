package org.example.minisocial.services;

import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.example.minisocial.ejbs.*;

@Singleton
@Startup
public class DataInitializer {

    @PersistenceContext
    private EntityManager em;

    @EJB
    private NotificationService notificationService;

    @PostConstruct
    public void init() {
        // 1. USERS
        User admin = new User();
        admin.setEmail("admin@example.com");
        admin.setPassword("AdminPass123");
        admin.setName("Alice Admin");
        admin.setBio("System administrator");
        admin.setRole(Role.ADMIN);

        User user1 = new User();
        user1.setEmail("john@example.com");
        user1.setPassword("JohnPass123");
        user1.setName("John Doe");
        user1.setBio("Java enthusiast");
        user1.setRole(Role.USER);

        User user2 = new User();
        user2.setEmail("jane@example.com");
        user2.setPassword("JanePass123");
        user2.setName("Jane Smith");
        user2.setBio("Book lover");
        user2.setRole(Role.USER);

        User user3 = new User();
        user3.setEmail("bob@example.com");
        user3.setPassword("BobPass123");
        user3.setName("Bob Brown");
        user3.setBio("Loves coding and coffee");
        user3.setRole(Role.USER);

        em.persist(admin);
        em.persist(user1);
        em.persist(user2);
        em.persist(user3);

        // 2. FRIENDSHIPS (mutual)
        user1.addFriend(user2);
        user2.addFriend(user1);

        user1.addFriend(admin);
        admin.addFriend(user1);

        user2.addFriend(user3);
        user3.addFriend(user2);

        // No need to persist again; JPA will cascade on transaction commit

        // 3. POSTS (with and without media)
        Post post1 = new Post(user1,"Excited to join MiniSocial!");
        em.persist(post1);

        Post post2 = new Post(user2,"Check out this cool Java meme!");

        post2.setImageUrl("https://i.imgur.com/java-meme.png");

        em.persist(post2);

        Post post3 = new Post(admin,"Welcome everyone! Let's build something great.");
        em.persist(post3);

        // 4. LIKES & COMMENTS
        Like like1 = new Like(user2,post1);
        em.persist(like1);

        Comment comment1 = new Comment(admin,post2, "Nice meme! 😂");
        em.persist(comment1);

        // 5. GROUPS (open and closed)
        Group javaGroup = new Group("Java Enthusiasts","A group for Java lovers.",user1,true);
        javaGroup.getAdmins().add(user1);
        javaGroup.getMembers().add(user1);
        javaGroup.getMembers().add(user2);

        em.persist(javaGroup);
        user1.getGroups().add(javaGroup);
        user2.getGroups().add(javaGroup);
        em.merge(user1);
        em.merge(user2);

        Group bookClub = new Group("Book Club","Discuss your favorite books here!",user2, false);
        bookClub.getAdmins().add(user2);
        bookClub.getMembers().add(user2);
        bookClub.setIsOpen(false);

        em.persist(bookClub);
        user2.getGroups().add(bookClub);
        em.merge(user2);

        // 6. GROUP JOIN REQUEST (pending)
        GroupJoinRequest joinReq = new GroupJoinRequest(user3,bookClub);
        em.persist(joinReq);

        // 7. GROUP POST
        Post groupPost = new Post(user1,"Welcome to the Java Enthusiasts group!");
        groupPost.setGroup(javaGroup);
        em.persist(groupPost);

        // 8. Promote admin in group
        javaGroup.getAdmins().add(admin);
        javaGroup.getMembers().add(admin);
        em.merge(javaGroup);

        // 9. More interactions
        Like like2 = new Like(user2,groupPost);
        em.persist(like2);

        Comment comment2 = new Comment(user2,groupPost,"Happy to be here!");
        em.persist(comment2);

        // 10. Friend request (pending)
        FriendRequest fr = new FriendRequest(user3,admin);
        em.persist(fr);
        notificationService.notifyFriendRequestReceived(user3.getId(), admin.getId());

        // 11. Approve group join request for user3 (simulate admin action)
        joinReq.setStatus(RequestState.Accepted);
        bookClub.getMembers().add(user3);
        em.merge(joinReq);
        em.merge(bookClub);

        // 12. Book Club group post
        Post clubPost = new Post(user2,"What's everyone reading this month?");
        clubPost.setGroup(bookClub);
        em.persist(clubPost);

        // 13. ActivityLog (bonus)
        ActivityLog log = new ActivityLog(user1,"Posted status update","Excited to join MiniSocial!");
        em.persist(log);

        // Done!
        System.out.println("=== MiniSocial sample data initialized ===");
    }
}
