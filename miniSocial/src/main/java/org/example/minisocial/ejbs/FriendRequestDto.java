package org.example.minisocial.ejbs;

import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.util.Objects;

/**
 * DTO for {@link FriendRequest}
 */
public class FriendRequestDto implements Serializable {

    private RequestState status;
    @NotNull
    private UserDto sender;
    @NotNull
    private UserDto receiver;
    @NotNull
    private Long id;

    public FriendRequestDto(){}
    public FriendRequestDto(RequestState status, UserDto sender, UserDto receiver,
                            Long id) {
        this.status = status;
        this.sender = sender;
        this.receiver = receiver;
        this.id = id;
    }

    public RequestState getStatus() {
        return status;
    }

    public UserDto getSender() {
        return sender;
    }

    public UserDto getReceiver() {
        return receiver;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        FriendRequestDto entity = (FriendRequestDto) o;
        return Objects.equals(this.status, entity.status) &&
                Objects.equals(this.sender, entity.sender) &&
                Objects.equals(this.receiver, entity.receiver);
    }

    @Override
    public int hashCode() {
        return Objects.hash(status, sender, receiver);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "(" +
                "status = " + status + ", " +
                "sender = " + sender + ", " +
                "receiver = " + receiver + ")";
    }

    public Long getId() {
        return id;
    }
}