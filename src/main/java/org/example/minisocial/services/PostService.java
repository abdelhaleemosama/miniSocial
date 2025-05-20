package org.example.minisocial.services;



import java.time.Instant;
import java.util.Date;
import java.util.List;

import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import org.example.minisocial.ejbs.*;

@Stateless
public class PostService {

	@PersistenceContext(unitName = "hello")
	private EntityManager em;

	@EJB
	private ActivityLogService activityLogService;

	@EJB
	private NotificationService notificationService;
	public Post createPost(Post post, Long userId) {
		User user = em.find(User.class, userId);
		if (user == null) {
			 throw new IllegalArgumentException("Invalid User!");
		}
		user.addPost(post);
		em.merge(user);
		em.persist(post);
		activityLogService.logActivity(userId,"Create Post", "Created Post non group specific");
		return post;
	}
	
	public Post createGroupSpecificPost(Post post, Long userId, Long groupId) {
		User user = em.find(User.class, userId);
		if (user == null) {
			 throw new IllegalArgumentException("Invalid User!");
		}
		Group group = em.find(Group.class, groupId);
		if (group == null) {
			 throw new IllegalArgumentException("Invalid Group!");
		}
		
		if (!group.getMembers().contains(user)) {
            throw new SecurityException("User is not a member of the group");
        }
		group.getPosts().add(post);
		post.setGroup(group);
		em.persist(post);
		em.merge(group);
        return post;
	}
	
	public Post updatePost(Long postId, Post updatedPost) {
		Post post = em.find(Post.class,postId);
		if (post == null) {
			 throw new IllegalArgumentException("Invalid Post!");
		}
		post.setContent(updatedPost.getContent());
	    post.setImageUrl(updatedPost.getImageUrl());
	    post.setLinkUrl(updatedPost.getLinkUrl());
	    post.setUpdatedAt(Date.from(Instant.now()));
		return post;
	}
	
	public void deletePost(Long postId) {
        Post post = em.find(Post.class, postId);
        if (post == null) {
        	throw new IllegalArgumentException("Invalid Post!");
        }
        em.remove(post);
    }
	
	public LikeDto addLike(Long userId, Long postId) {
		User user = em.find(User.class, userId);
		if (user == null) {
			 throw new IllegalArgumentException("Invalid User!");
		}
		Post post = em.find(Post.class, postId);
        if (post == null) {
        	throw new IllegalArgumentException("Invalid Post!");
        }
        
        Group postGroup = post.getGroup();
        if (postGroup != null && user.getGroups().contains(postGroup)) {
        	throw new IllegalArgumentException("Unauthorized Action!");
		}
        
        Like like = new Like(user, post);
        
        em.persist(like);
		notificationService.notifyPostLiked(post.getAuthor().getId(),userId,postId);
		return new LikeDto(like.getLikeId(),like.getLikeDate(),like.getUser().toUserDto());
	}
	
	public CommentDto addComment(Long userId, Long postId, String Content) {
		User user = em.find(User.class, userId);
		if (user == null) {
			 throw new IllegalArgumentException("Invalid User!");
		}
		Post post = em.find(Post.class, postId);
        if (post == null) {
        	throw new IllegalArgumentException("Invalid Post!");
        }
        Group postGroup = post.getGroup();
        if (postGroup != null && user.getGroups().contains(postGroup)) {
        	throw new IllegalArgumentException("Unauthorized Action!");
		}
        
        Comment comment = new Comment(user, post, Content);
        
        em.persist(comment);
		notificationService.notifyComment(post.getAuthor().getId(),userId,postId,Content);
		return new CommentDto(comment.getCommentId(), comment.getContent(), comment.getCreatedAt(),comment.getUser().toUserDto());
	}
	
	public void removeComment(Long postId, Long commentId) {
		Post post = em.find(Post.class, postId);
        if (post == null) {
        	throw new IllegalArgumentException("Invalid Post!");
        }
        Comment comment = em.find(Comment.class, commentId);
        if (comment == null) {
        	throw new IllegalArgumentException("Invalid Comment!");
        }
        em.remove(comment);
        post.getComments().remove(comment);
        em.merge(post);
    }
	
	public void updateComment(Long postId, Long commentId, String content) {
		Post post = em.find(Post.class, postId);
        if (post == null) {
        	throw new IllegalArgumentException("Invalid Post!");
        }
        Comment comment = em.find(Comment.class, commentId);
        if (comment == null) {
        	throw new IllegalArgumentException("Invalid Comment!");
        }
        comment.setContent(content);
        em.merge(comment);
    }
	
	public void removeLike(Long postId, Long likeId) {
		Post post = em.find(Post.class, postId);
        if (post == null) {
        	throw new IllegalArgumentException("Invalid Post!");
        }
        Like like = em.find(Like.class, likeId);
        if (like == null) {
        	throw new IllegalArgumentException("Invalid Like!");
        }
        em.remove(like);
        post.getLikes().remove(like);
        em.merge(post);
    }
	
	public List<Comment> getComments(Long postId) {
		Post post = em.find(Post.class, postId);
        if (post == null) {
        	throw new IllegalArgumentException("Invalid Post!");
        }
        return List.copyOf(post.getComments());
	}
	public List<Like> getLikes(Long postId) {
		Post post = em.find(Post.class, postId);
        if (post == null) {
        	throw new IllegalArgumentException("Invalid Post!");
        }
        return List.copyOf(post.getLikes());
	}
	
	
	public List<Post> getFeed(Long userId){
		User user = em.find(User.class, userId);
		if (user == null) {
			 throw new IllegalArgumentException("Invalid User!");
		}
		TypedQuery<Post> postsQuery = em.createQuery(
				"SELECT DISTINCT p FROM Post p " +
				"LEFT JOIN p.group g " +
				"WHERE p.author.id = :userId " +
				"OR (" +
				"p.author IN (" +
				"SELECT f FROM User u JOIN u.friends f WHERE u.id = :userId" +
				") " +
				"AND (g IS NULL OR g IN (" +
				"SELECT gr FROM User u JOIN u.groups gr WHERE u.id = :userId" +
				"))" +
				") " +
				"ORDER BY p.createdAt DESC", Post.class);
		postsQuery.setParameter("userId", userId);
		
		return postsQuery.getResultList();
		
	}


	
}
