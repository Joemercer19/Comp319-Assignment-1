package messaging;

public class PrimaryEmailProvider extends SimulatedProvider {
    public PrimaryEmailProvider(MessageProvider next, int costInPence, boolean available) {
        super("Primary Email", next, costInPence, available);
    }

    @Override
    public boolean trySend(Message message) {
        EmailAddress email = message.getRecipient().getEmailAddress();
        return attemptDelivery(message, email == null ? null : email.getEmail());
    }
}
