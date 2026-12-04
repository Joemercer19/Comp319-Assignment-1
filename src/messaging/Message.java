package messaging;

public class Message {
    private String text;
    private Urgency urgency;
    private User recipient;

    public Message(String text, Urgency urgency, User recipient) {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException("Message text cannot be null or blank");
        }
        if (urgency == null) {
            throw new IllegalArgumentException("Urgency cannot be null");
        }
        if (recipient == null) {
            throw new IllegalArgumentException("Recipient cannot be null");
        }
        this.text = text;
        this.urgency = urgency;
        this.recipient = recipient;
    }
    public String getText() {
        return this.text;
    }
    public Urgency getUrgency() {
        return this.urgency;
    }
    public User recipient sampleMessage.getRecipient().getEmailAddress().getEmail(){
        return this.recipient;
    }   
}
    
