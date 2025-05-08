package org.example.minisocial.services;

import jakarta.annotation.Resource;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.jms.JMSContext;
import jakarta.jms.Queue;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.example.minisocial.ejbs.EventType;
import org.example.minisocial.ejbs.Notification;
import org.example.minisocial.ejbs.User;
import org.example.minisocial.jms.NotificationEvent;

@Stateless
public class NotificationService {

    @Resource(lookup = "java:jboss/exported/jms/queue/MyTrelloQueue")
    private Queue notificationQueue;

    @Inject
    private JMSContext jmsContext;

    @PersistenceContext
    private EntityManager em;


    public void notifyFriendRequestReceived(Long recipientId, Long senderId) {
        NotificationEvent event = new NotificationEvent(
                "FRIEND_REQUEST_RECEIVED",
                recipientId,
                "{\"senderId\":" + senderId + "}"
        );
        sendEvent(event);
    }

    public void notifyPostLiked(Long recipientId, Long likerId, Long postId) {
        NotificationEvent event = new NotificationEvent(
                "POST_LIKED",
                recipientId,
                "{\"likerId\":" + likerId + ",\"postId\":" + postId + "}"
        );
        sendEvent(event);
    }

    public void notifyComment(Long recipientId, Long commenterId, Long postId, String commentText) {
        NotificationEvent event = new NotificationEvent(
                "COMMENT",
                recipientId,
                "{\"commenterId\":" + commenterId + ",\"postId\":" + postId + ",\"text\":\"" + commentText + "\"}"
        );
        sendEvent(event);
    }

    public void notifyGroupJoin(Long recipientId, Long groupId, Long joinerId) {
        NotificationEvent event = new NotificationEvent(
                "GROUP_JOIN",
                recipientId,
                "{\"groupId\":" + groupId + ",\"joinerId\":" + joinerId + "}"
        );
        sendEvent(event);
    }

    public void notifyGroupApproval(Long recipientId, Long groupId) {
        NotificationEvent event = new NotificationEvent(
                "GROUP_APPROVAL",
                recipientId,
                "{\"groupId\":" + groupId + "}"
        );
        sendEvent(event);
    }
    public void notifyGroupLeave(Long recipientId, Long groupId) {
        NotificationEvent event = new NotificationEvent(
                "GROUP_LEAVE",
                recipientId,
                "{\"groupId\":" + groupId + "}"
        );
        sendEvent(event);
    }


    private void sendEvent(NotificationEvent event) {
        jmsContext.createProducer().send(notificationQueue, event);
    }


    public void persistNotification(NotificationEvent event) {
        User recipient = em.find(User.class, event.getRecipientId());
        if (recipient == null) {
            System.err.println("Recipient not found for notification: " + event.getRecipientId());
            return;
        }
        EventType type = EventType.valueOf(event.getEventType());
        Notification notification = new Notification(recipient, type, event.getEventData());
        em.persist(notification);
    }
}
