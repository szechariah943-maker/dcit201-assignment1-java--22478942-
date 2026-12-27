// Name: Zechariah Samuel Egyei | ID: 22478942 | Question: 4 (Abstraction)

import java.time.LocalDateTime;

public class ScheduledEmailNotification extends EmailNotification implements Schedulable {
    private LocalDateTime scheduledTime;

    public ScheduledEmailNotification(String recipient, String subject, String message, LocalDateTime scheduledTime) {
        super(recipient, subject, message);
        this.scheduledTime = scheduledTime;
    }

    @Override
    public void schedule(LocalDateTime sendTime) {
        this.scheduledTime = sendTime;
    }

    @Override
    public LocalDateTime getScheduledTime() {
        return scheduledTime;
    }

    @Override
    public boolean isScheduled() {
        return scheduledTime != null && !isSent();
    }

    @Override
    public void cancelSchedule() {
        this.scheduledTime = null;
    }

    @Override
    public void send() {
        if (scheduledTime != null) {
            System.out.println("Dispatching scheduled email (slot: " + scheduledTime + ")...");
        }
        super.send();
        this.scheduledTime = null;
    }
}