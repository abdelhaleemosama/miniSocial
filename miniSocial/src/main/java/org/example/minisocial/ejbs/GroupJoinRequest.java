package org.example.minisocial.ejbs;

import java.text.SimpleDateFormat;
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

@Entity
public class GroupJoinRequest {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long requestId;

    @ManyToOne(optional = false)
    @JoinColumn(name = "userId")
    private User user;

    @ManyToOne(optional = false)
    @JoinColumn(name = "groupId")
    private Group group;

    @NotNull
    private RequestState status;
    
    @Temporal(TemporalType.DATE)
	private Date sentAtDate;
	
	@Temporal(TemporalType.DATE)
	private Date actionTakenAtDate;
	
	@ManyToOne
	@JoinColumn(name = "requestActionTakerId")
	private User requestActionTaker;

	public GroupJoinRequest() {}
	public GroupJoinRequest(User user, Group group) {
		this.user = user;
		this.group = group;
		this.sentAtDate = Date.from(Instant.now());
		this.status = RequestState.Pending;
	}

	public Long getRequestId() {
		return requestId;
	}

	public void setRequestId(Long requestId) {
		this.requestId = requestId;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Group getGroup() {
		return group;
	}

	public void setGroup(Group group) {
		this.group = group;
	}

	public RequestState getStatus() {
		return status;
	}

	public void setStatus(RequestState status) {
		this.status = status;
	}

	public Date getSentAtDate() {
		return sentAtDate;
	}

	public void setSentAtDate(Date sentAtDate) {
		this.sentAtDate = sentAtDate;
	}

	public Date getActionTakenAtDate() {
		return actionTakenAtDate;
	}

	public void setActionTakenAtDate(Date actionTakenAtDate) {
		this.actionTakenAtDate = actionTakenAtDate;
	}

	public User getRequestActionTaker() {
		return requestActionTaker;
	}

	public void setRequestActionTaker(User requestActionTaker) {
		this.requestActionTaker = requestActionTaker;
	}

	public GroupJoinRequestDto toDto() {
		return new GroupJoinRequestDto(
				requestId,
				this.status,
				formatDate(sentAtDate),
				formatDate(actionTakenAtDate),
				group.getId()
		);
	}

	private String formatDate(Date date) {
		if (date == null) return null;
		return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss").format(date);
	}
	
}
