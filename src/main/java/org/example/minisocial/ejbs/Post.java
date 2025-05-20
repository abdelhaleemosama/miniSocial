package org.example.minisocial.ejbs;

import java.time.Instant;
import java.util.*;
import java.util.stream.Collectors;

import jakarta.persistence.*;

import jakarta.validation.constraints.NotNull;

@Entity
public class Post {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long postId;
	
	@NotNull
	@ManyToOne
	@JoinColumn(name = "userId")
	private User author;
	
	@ManyToOne
	@JoinColumn(name = "groupId")
	private Group group;
	
	private String content;
	
	private String imageUrl;

    private String linkUrl;
    
    private Date createdAt;
    private Date updatedAt;
    
    @OneToMany(mappedBy = "post", cascade = CascadeType.REMOVE, fetch = FetchType.EAGER)
    private Set<Like> likes;
    @OneToMany(mappedBy = "post", cascade = CascadeType.REMOVE, fetch = FetchType.EAGER)
    private Set<Comment> comments;
    
    public Post() {};
    
    public Post(User author, String content ) {
		this.author = author;
		this.content = content;
		this.createdAt = Date.from(Instant.now());
	}
	
	public Long getPostId() {return postId;}
	public User getAuthor() {
		return author;
	}
	public void setAuthor(User author) {
		this.author = author;
	}
	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}
	public String getImageUrl() {
		return imageUrl;
	}
	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}
	public String getLinkUrl() {
		return linkUrl;
	}
	public void setLinkUrl(String linkUrl) {
		this.linkUrl = linkUrl;
	}
	public Date getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(Date createdAt) {
		this.createdAt = createdAt;
	}
	public Date getUpdatedAt() {
		return updatedAt;
	}
	public void setUpdatedAt(Date updatedAt) {
		this.updatedAt = updatedAt;
	}
	public Group getGroup() {
		return group;
	}
	public void setGroup(Group group) {
		this.group = group;
	}
	public Set<Like> getLikes() {
		return likes;
	}
	public void setLikes(Set<Like> likes) {
		this.likes = likes;
	}
	public Set<Comment> getComments() {
		return comments;
	}
	public void setComments(Set<Comment> comments) {
		this.comments = comments;
	}


	public PostDto toDto() {
		// Map likes to LikeDto list
		List<LikeDto> likeDtos = (this.getLikes() == null) ? List.of() :
				(List<LikeDto>) this.getLikes().stream()
						.map(like -> new LikeDto(
								like.getLikeId(),
								like.getLikeDate(),
								like.getUser().toUserDto()
						))
						.collect(Collectors.toList());

		// Map comments to CommentDto list
		List<CommentDto> commentDtos = (this.getComments() == null) ? List.of() :
				(List<CommentDto>) this.getComments().stream()
						.map(comment -> new CommentDto(
								comment.getCommentId(),
								comment.getContent(),
								comment.getCreatedAt(),
								comment.getUser().toUserDto()
						))
						.collect(Collectors.toList());

		PostDto dto = new PostDto(
				this.getPostId(),
				this.getAuthor() != null ? this.getAuthor().getId() : null,
				this.getAuthor() != null ? this.getAuthor().getName() : null,
				this.getAuthor() != null ? this.getAuthor().getEmail() : null,
				this.getAuthor() != null ? this.getAuthor().getRole() : null,
				this.getContent(),
				this.getImageUrl(),
				this.getLinkUrl(),
				this.getCreatedAt(),
				this.getUpdatedAt(),
				likeDtos,
				commentDtos
		);
		if (this.getGroup() != null) {
			dto.setGroupId(this.getGroup().getId());
			dto.setGroupName(this.getGroup().getName());
		}
		return dto;
	}

	public PostDto1 toDto1() {
		PostDto1 dto = new PostDto1(postId,content,imageUrl,linkUrl,createdAt,updatedAt);
		return dto;
	}

}
