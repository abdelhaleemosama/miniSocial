package org.example.minisocial.jms;

import jakarta.ejb.ActivationConfigProperty;
import jakarta.ejb.EJB;
import jakarta.ejb.MessageDriven;
import jakarta.jms.Message;
import jakarta.jms.MessageListener;
import jakarta.jms.ObjectMessage;
import org.example.minisocial.services.NotificationService;

@MessageDriven(
        activationConfig = {
                @ActivationConfigProperty(propertyName = "destinationType", propertyValue = "jakarta.jms.Queue"),
                @ActivationConfigProperty(propertyName = "destination", propertyValue = "java:jboss/exported/jms/queue/MyTrelloQueue")
        }//queue/myTrelloQueue, jms/queue/MyTrelloQueue, java:jboss/exported/jms/queue/MyTrelloQueue

)
public class NotificationMDB implements MessageListener {

    @EJB
    private NotificationService notificationService;

    @Override
    public void onMessage(Message message) {
        try {
            if (message instanceof ObjectMessage) {
                ObjectMessage objMsg = (ObjectMessage) message;
                NotificationEvent event = (NotificationEvent) objMsg.getObject();
                notificationService.persistNotification(event);
                System.out.println("Notification received: " + event.getEventType()
                        + "\n recipient : " + event.getRecipientId() + "\n event data: " + event.getEventData());
            } else {
                System.err.println("Received unsupported JMS message type: " + message.getClass());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
