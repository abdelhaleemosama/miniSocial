package org.example.minisocial.services;
import jakarta.annotation.Resource;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.jms.JMSContext;
import jakarta.jms.Queue;
import org.example.minisocial.jms.ActivityLogMessage;

@Stateless
public class ActivityLogService {
    @Inject
    private JMSContext jmsContext;

    @Resource(lookup = "java:/jms/queue/ActivityLogQueue")
    private Queue activityLogQueue;

    public void logActivity(Long userId, String action, String details) {
        ActivityLogMessage msg = new ActivityLogMessage(userId, action, details);
        jmsContext.createObjectMessage(msg);
        jmsContext.createProducer().send(activityLogQueue, msg);
    }
}
