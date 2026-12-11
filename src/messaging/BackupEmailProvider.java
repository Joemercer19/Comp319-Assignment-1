package messaging;

public class BackupEmailProvider extends SimulatedProvider {
    public BackupEmailProvider(MessageProvider next, int costInPence, boolean available) {
        super("Backup Email", next, costInPence, available);
    }

    @Override
    public boolean trySend(Message message) {
        EmailAddress email = message.getRecipient().getEmailAddress();
        return attemptDelivery(message, email == null ? null : email.getEmail());
    }
}
