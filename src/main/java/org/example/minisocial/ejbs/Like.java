package org.example.minisocial.ejbs;



import java.time.Instant;
import java.util.Date;
import java.util.Set;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "post_likes")
public class Like {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long likeId;

	@NotNull
    @ManyToOne
    @JoinColumn(name = "userId")
    private User user;

	@NotNull
    @ManyToOne
    @JoinColumn(name = "postId")
    private Post post;
	
	public Like(@NotNull User user, @NotNull Post post) {
		super();
		this.user = user;
		this.post = post;
		this.likeDate = Date.from(Instant.now());
	}

	@NotNull
	@Temporal(TemporalType.DATE)
	private Date likeDate;

	public Like() {

	}

	public Long getLikeId() {return likeId;}
	public void setLikeId(Long likeId) {this.likeId = likeId;}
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


	public Date getLikeDate() {
		return likeDate;
	}

	public void setLikeDate(Date likeDate) {
		this.likeDate = likeDate;
	}
}
