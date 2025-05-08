package org.example.minisocial.ejbs;

import jakarta.json.bind.annotation.JsonbDateFormat;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

/**
 * DTO for {@link GroupJoinRequest}
 */
public class GroupJoinRequestDto implements Serializable {
    private final Long requestId;
    @NotNull
    private final RequestState status;
    private final String sentAtDate;
    private final String actionTakenAtDate;
    private final Long groupId;

    public GroupJoinRequestDto(Long requestId, RequestState status, String sentAtDate, String actionTakenAtDate, Long groupId) {
        this.requestId = requestId;
        this.status = status;
        this.sentAtDate = sentAtDate;
        this.actionTakenAtDate = actionTakenAtDate;
        this.groupId = groupId;
    }

    public Long getRequestId() {
        return requestId;
    }

    public RequestState getStatus() {
        return status;
    }

    public String  getSentAtDate() {
        return sentAtDate;
    }
    public String getActionTakenAtDate() {
        return actionTakenAtDate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        GroupJoinRequestDto entity = (GroupJoinRequestDto) o;
        return Objects.equals(this.requestId, entity.requestId) &&
               Objects.equals(this.status, entity.status) &&
               Objects.equals(this.sentAtDate, entity.sentAtDate) &&
               Objects.equals(this.actionTakenAtDate, entity.actionTakenAtDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(requestId, status, sentAtDate, actionTakenAtDate);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "(" +
               "requestId = " + requestId + ", " +
               "groupId = " + groupId + ", " +
               "status = " + status + ", " +
               "sentAtDate = " + sentAtDate + ", " +
               "actionTakenAtDate = " + actionTakenAtDate + ")";
    }

    public Long getGroupId() {
        return groupId;
    }
}