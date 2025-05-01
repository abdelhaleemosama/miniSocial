package ejbs;


import java.util.Date;
import java.time.Instant;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;

@Entity
public class FriendRequest {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotNull
	private RequestState status;
	
	//By ID ??
	@NotNull
	private User sender;
	@NotNull
	private User receiver;
	
	@Temporal(TemporalType.DATE)
	private Date sentAtDate;
	
	@Temporal(TemporalType.DATE)
	private Date actionTakenAtDate;
	
	
	public FriendRequest() {};
	public FriendRequest(User sender, User receiver ) {
		this.receiver = receiver;
		this.sender = sender;
		this.sentAtDate = Date.from(Instant.now());
		this.status = RequestState.Pending;
	}
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public RequestState getStatus() {
		return status;
	}
	public void setStatus(RequestState status) {
		this.status = status;
	}
	public User getReceiver() {
		return receiver;
	}
	public void setReceiver(User receiver) {
		this.receiver = receiver;
	}
	public User getReciever() {
		return receiver;
	}
	public void setReciever(User reciever) {
		this.receiver = reciever;
	}
	public User getSender() {
		return sender;
	}
	public void setSender(User sender) {
		this.sender = sender;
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
	
	
}
