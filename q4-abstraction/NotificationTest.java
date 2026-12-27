// Name: Zechariah Samuel Egyei | ID: 22478942 | Question: 4 (Abstraction)

import java.time.LocalDateTime;

public class NotificationTest {
    public static void main(String[] args) {
        EmailNotification instantEmail = new EmailNotification(
            "latrell@ug.edu.gh",
            "DCIT 201 Lab",
            "Assignment 1 Q4 ready for review."
        );

        ScheduledEmailNotification scheduledEmail = new ScheduledEmailNotification(
            "moni@example.com",
            "Check-in",
            "Hope your week is going well.",
            LocalDateTime.of(2026, 12, 28, 9, 0)
        );

        System.out.println("Scheduled before send: " + scheduledEmail.isScheduled() + " (" + scheduledEmail.getScheduledTime() + ")");
        scheduledEmail.cancelSchedule();
        System.out.println("Scheduled after cancel: " + scheduledEmail.isScheduled());
        scheduledEmail.schedule(LocalDateTime.of(2026, 12, 28, 10, 30));
        System.out.println("Rescheduled: " + scheduledEmail.isScheduled() + " (" + scheduledEmail.getScheduledTime() + ")");

        Notification[] queue = { instantEmail, scheduledEmail };

        for (Notification n : queue) {
            System.out.println("Before -> " + n.getSummary());
            n.send();
            System.out.println("After  -> " + n.getSummary());
            System.out.println("---");
        }
    }
}