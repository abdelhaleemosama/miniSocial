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
	
	private User requestActionTaker;

	public GroupJoinRequest() {};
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

	
}
