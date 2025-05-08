package org.example.minisocial.ejbs;

import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

/**
 * DTO for {@link Like}
 */
public class LikeDto implements Serializable {
    private final Long likeId;
    @NotNull
    private final Date likeDate;
    @NotNull
    private final UserDto user;

    public LikeDto(Long likeId, Date likeDate,
                   UserDto user) {
        this.likeId = likeId;
        this.likeDate = likeDate;
        this.user = user;
    }

    public Long getLikeId() {
        return likeId;
    }


    public Date getLikeDate() {
        return likeDate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        LikeDto entity = (LikeDto) o;
        return Objects.equals(this.likeId, entity.likeId) &&
                Objects.equals(this.likeDate, entity.likeDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(likeId, likeDate);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "(" +
                "likeId = " + likeId + ", " +
                "likeDate = " + likeDate + ")";
    }

    public UserDto getUser() {
        return user;
    }
}