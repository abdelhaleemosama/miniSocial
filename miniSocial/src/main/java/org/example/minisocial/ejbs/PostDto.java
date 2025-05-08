package org.example.minisocial.ejbs;

import java.io.Serializable;
import java.util.*;

/**
 * DTO for {@link Post}
 */
public class PostDto implements Serializable {

    private Long postId;
    private Long authorId;
    private String authorName;
    private String authorEmail;
    private Role authorRole;
    private Long groupId;
    private String groupName;
    private String content;
    private String imageUrl;
    private String linkUrl;
    private Date createdAt;
    private Date updatedAt;
    private  List<LikeDto> likes;
    private  List<CommentDto> comments;

    public PostDto(Long postId, Long authorId, String authorName, String authorEmail, Role authorRole, String content,
                   String imageUrl, String linkUrl, Date createdAt, Date updatedAt,
                    List<LikeDto> likes,  List<CommentDto> comments) {
        this.postId = postId;
        this.authorId = authorId;
        this.authorName = authorName;
        this.authorEmail = authorEmail;
        this.authorRole = authorRole;
        this.content = content;
        this.imageUrl = imageUrl;
        this.linkUrl = linkUrl;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.likes = likes;
        this.comments = comments;
    }

    public Long getPostId() {
        return postId;
    }

    public Long getAuthorId() {
        return authorId;
    }

    public String getAuthorName() {
        return authorName;
    }

    public String getAuthorEmail() {
        return authorEmail;
    }

    public Role getAuthorRole() {
        return authorRole;
    }

    public Long getGroupId() {
        return groupId;
    }

    public String getGroupName() {
        return groupName;
    }

    public String getContent() {
        return content;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public String getLinkUrl() {
        return linkUrl;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }

    public  List<LikeDto> getLikes() {
        return likes;
    }

    public  List<CommentDto> getComments() {
        return comments;
    }

    public void setAuthorId(Long authorId) {
        this.authorId = authorId;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public void setAuthorEmail(String authorEmail) {
        this.authorEmail = authorEmail;
    }

    public void setAuthorRole(Role authorRole) {
        this.authorRole = authorRole;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setLinkUrl(String linkUrl) {
        this.linkUrl = linkUrl;
    }

    public void setLikes( List<LikeDto> likes) {
        this.likes = likes;
    }

    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public void setComments( List<CommentDto> comments) {
        this.comments = comments;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PostDto entity = (PostDto) o;
        return Objects.equals(this.postId, entity.postId) &&
                Objects.equals(this.authorId, entity.authorId) &&
                Objects.equals(this.authorName, entity.authorName) &&
                Objects.equals(this.authorEmail, entity.authorEmail) &&
                Objects.equals(this.authorRole, entity.authorRole) &&
                Objects.equals(this.groupId, entity.groupId) &&
                Objects.equals(this.groupName, entity.groupName) &&
                Objects.equals(this.content, entity.content) &&
                Objects.equals(this.imageUrl, entity.imageUrl) &&
                Objects.equals(this.linkUrl, entity.linkUrl) &&
                Objects.equals(this.createdAt, entity.createdAt) &&
                Objects.equals(this.updatedAt, entity.updatedAt) &&
                Objects.equals(this.likes, entity.likes) &&
                Objects.equals(this.comments, entity.comments);
    }

    @Override
    public int hashCode() {
        return Objects.hash(postId, authorId, authorName, authorEmail, authorRole, groupId, groupName, content, imageUrl, linkUrl, createdAt, updatedAt, likes, comments);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "(" +
                "postId = " + postId + ", " +
                "authorId = " + authorId + ", " +
                "authorName = " + authorName + ", " +
                "authorEmail = " + authorEmail + ", " +
                "authorRole = " + authorRole + ", " +
                "groupId = " + groupId + ", " +
                "groupName = " + groupName + ", " +
                "content = " + content + ", " +
                "imageUrl = " + imageUrl + ", " +
                "linkUrl = " + linkUrl + ", " +
                "createdAt = " + createdAt + ", " +
                "updatedAt = " + updatedAt + ", " +
                "likes = " + likes + ", " +
                "comments = " + comments + ")";
    }

    public void setGroupId(Long groupId) {
        this.groupId = groupId;
    }
}