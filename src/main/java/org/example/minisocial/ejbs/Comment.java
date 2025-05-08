package org.example.minisocial.ejbs;



import java.time.Instant;
import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
public class Comment {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long commentId;

    @ManyToOne(optional = false)
    @JoinColumn(name = "userId")
    private User user;
    
    
    @ManyToOne(optional = false)
    @JoinColumn(name = "postId")
    private Post post;

    @NotNull
    @Size(max = 1000)
    private String content;

    @NotNull
    @Temporal(TemporalType.DATE)
    private Date createdAt;

    
    
    public Comment(User user, Post post, @NotNull @Size(max = 1000) String content) {
		this.user = user;
		this.post = post;
		this.content = content;
		this.createdAt = Date.from(Instant.now());
	}

	public Comment() {

	}

	public Long getCommentId() {
		return commentId;
	}

	public void setCommentId(Long commentId) {
		this.commentId = commentId;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Post getPost() {
		return post;
	}

	public void setPost(Post post) {
		this.post = post;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public Date getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Date createdAt) {
		this.createdAt = createdAt;
	}
    
}
