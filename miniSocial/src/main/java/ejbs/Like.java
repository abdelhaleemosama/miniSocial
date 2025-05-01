package ejbs;



import java.time.Instant;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;

@Entity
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
