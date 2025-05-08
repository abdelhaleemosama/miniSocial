package org.example.minisocial.jms;

import java.io.Serializable;

public class NotificationEvent implements Serializable {
    private String eventType; // e.g., "FRIEND_REQUEST", "POST_LIKE", etc.//switch to enum
    private Long recipientId;
    private String eventData; // JSON string with extra info

    public NotificationEvent() {}
    public NotificationEvent(String eventType, Long recipientId, String eventData) {
        this.eventType = eventType;
        this.recipientId = recipientId;
        this.eventData = eventData;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public Long getRecipientId() {
        return recipientId;
    }

    public void setRecipientId(Long recipientId) {
        this.recipientId = recipientId;
    }

    public String getEventData() {
        return eventData;
    }

    public void setEventData(String eventData) {
        this.eventData = eventData;
    }
}
