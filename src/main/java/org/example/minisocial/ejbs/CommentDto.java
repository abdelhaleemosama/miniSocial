package org.example.minisocial.ejbs;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

/**
 * DTO for {@link Comment}
 */
public class CommentDto implements Serializable {
    private final Long commentId;
    @NotNull
    @Size(max = 1000)
    private final String content;
    @NotNull
    private final Date createdAt;
    private final UserDto user;

    public CommentDto(Long commentId, String content, Date createdAt,
                      UserDto user) {
        this.commentId = commentId;
        this.content = content;
        this.createdAt = createdAt;
        this.user = user;
    }

    public Long getCommentId() {
        return commentId;
    }


    public String getContent() {
        return content;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CommentDto entity = (CommentDto) o;
        return Objects.equals(this.commentId, entity.commentId) &&
                Objects.equals(this.content, entity.content) &&
                Objects.equals(this.createdAt, entity.createdAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(commentId, content, createdAt);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "(" +
                "commentId = " + commentId + ", " +
                "content = " + content + ", " +
                "createdAt = " + createdAt + ")";
    }

    public UserDto getUser() {
        return user;
    }
}