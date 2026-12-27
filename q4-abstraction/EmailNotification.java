// Name: Zechariah Samuel Egyei | ID: 22478942 | Question: 4 (Abstraction)

public class EmailNotification extends Notification {
    private String subject;

    public EmailNotification(String recipient, String subject, String message) {
        super(recipient, message);
        this.subject = subject;
    }

    public String getSubject() {
        return subject;
    }

    @Override
    public void send() {
        System.out.println("Sending EMAIL to " + getRecipient() + " | Subject: " + subject + " | Body: " + getMessage());
        markSent();
    }
}