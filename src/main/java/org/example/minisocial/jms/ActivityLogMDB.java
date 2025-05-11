package org.example.minisocial.jms;

import jakarta.ejb.ActivationConfigProperty;
import jakarta.ejb.MessageDriven;
import jakarta.jms.Message;
import jakarta.jms.MessageListener;
import jakarta.jms.ObjectMessage;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import org.example.minisocial.ejbs.ActivityLog;
import org.example.minisocial.jms.ActivityLogMessage;
import org.example.minisocial.ejbs.User;

@MessageDriven(
        activationConfig = {
                @ActivationConfigProperty(propertyName = "destinationType", propertyValue = "jakarta.jms.Queue"),
                @ActivationConfigProperty(propertyName = "destinationLookup", propertyValue = "java:/jms/queue/ActivityLogQueue")
        }
)
public class ActivityLogMDB implements MessageListener {

    @PersistenceContext
    private EntityManager em;

    @Override
    public void onMessage(Message message) {
        try {
            if (message instanceof ObjectMessage) {
                ObjectMessage objMsg = (ObjectMessage) message;
                ActivityLogMessage logMsg = (ActivityLogMessage) objMsg.getObject();

                User user = em.find(User.class, logMsg.getUserId());
                if (user != null) {
                    ActivityLog log = new ActivityLog(user, logMsg.getAction(), logMsg.getDetails());
                    em.persist(log);
                }
                System.out.println("Activity Log Print: " + logMsg.getAction()
                        + "\n recipient : " + logMsg.getUserId() + "\n event data: " + logMsg.getDetails());

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
