package messaging;

public class BackupSmsProvider extends SimulatedProvider {
    public BackupSmsProvider(MessageProvider next, int costInPence, boolean available) {
        super("Backup SMS", next, costInPence, available);
    }

    @Override
    public boolean trySend(Message message) {
        PhoneNumber phone = message.getRecipient().getPhoneNumber();
        return attemptDelivery(message, phone == null ? null : phone.getNumber());
    }
}
