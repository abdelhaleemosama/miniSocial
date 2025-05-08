package org.example.minisocial.ejbs;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

/**
 * DTO for {@link Post}
 */
public class PostDto1 implements Serializable {
    private final Long postId;
    private final String content;
    private final String imageUrl;
    private final String linkUrl;
    private final Date createdAt;
    private final Date updatedAt;

    public PostDto1(Long postId, String content, String imageUrl, String linkUrl, Date createdAt, Date updatedAt) {
        this.postId = postId;
        this.content = content;
        this.imageUrl = imageUrl;
        this.linkUrl = linkUrl;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getPostId() {
        return postId;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PostDto1 entity = (PostDto1) o;
        return Objects.equals(this.postId, entity.postId) &&
                Objects.equals(this.content, entity.content) &&
                Objects.equals(this.imageUrl, entity.imageUrl) &&
                Objects.equals(this.linkUrl, entity.linkUrl) &&
                Objects.equals(this.createdAt, entity.createdAt) &&
                Objects.equals(this.updatedAt, entity.updatedAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(postId, content, imageUrl, linkUrl, createdAt, updatedAt);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "(" +
                "postId = " + postId + ", " +
                "content = " + content + ", " +
                "imageUrl = " + imageUrl + ", " +
                "linkUrl = " + linkUrl + ", " +
                "createdAt = " + createdAt + ", " +
                "updatedAt = " + updatedAt + ")";
    }
}