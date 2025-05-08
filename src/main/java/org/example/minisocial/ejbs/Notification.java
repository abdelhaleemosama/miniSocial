package org.example.minisocial.ejbs;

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

//For now event types are enum, 
//might be converted to inheritance and polymorphism later on
@Entity
public class Notification {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long notificationId;

    @ManyToOne(optional = false)
    @JoinColumn(name = "recipientId")
    private User recipient;

    @NotNull
    private Boolean isRead;

	@NotNull
    private EventType eventType;

    
    @NotNull
    private String eventData;
    
    @NotNull
    @Temporal(TemporalType.DATE)
    private Date createdAt;
    
    
    public Notification() {};
    public Notification(User recipient, @NotNull EventType eventType, @NotNull String eventData) {
		super();
		this.recipient = recipient;
		this.isRead = false;
		this.eventType = eventType;
		this.eventData = eventData;
		this.createdAt = Date.from(Instant.now());
	}

	public Long getNotificationId() {
		return notificationId;
	}

	public void setNotificationId(Long notificationId) {
		this.notificationId = notificationId;
	}

	public User getRecipient() {
		return recipient;
	}

	public void setRecipient(User recipient) {
		this.recipient = recipient;
	}

	public Boolean getIsRead() {
		return isRead;
	}

	public void setIsRead(Boolean isRead) {
		this.isRead = isRead;
	}

	public EventType getEventType() {
		return eventType;
	}

	public void setEventType(EventType eventType) {
		this.eventType = eventType;
	}

	public String getEventData() {
		return eventData;
	}

	public void setEventData(String eventData) {
		this.eventData = eventData;
	}

	public Date getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Date createdAt) {
		this.createdAt = createdAt;
	}
    
}
