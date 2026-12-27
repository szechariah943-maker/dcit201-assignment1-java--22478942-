// Name: Zechariah Samuel Egyei | ID: 22478942 | Question: 4 (Abstraction)

public abstract class Notification {
    private String recipient;
    private String message;
    private boolean sent;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
        this.sent = false;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public boolean isSent() {
        return sent;
    }

    protected void markSent() {
        this.sent = true;
    }

    public abstract void send();

    public String getSummary() {
        String status = sent ? "SENT" : "PENDING";
        return "[" + status + "] To: " + recipient + " | Message: " + message;
    }
}