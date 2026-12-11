package messaging;

public class CSoftSmsProvider extends SimulatedProvider {
    public CSoftSmsProvider(MessageProvider next, int costInPence) {
        this(next, costInPence, true);
    }

    public CSoftSmsProvider(MessageProvider next, int costInPence, boolean available) {
        super("CSoft SMS", next, costInPence, available);
    }

    @Override
    public boolean trySend(Message message) {
        PhoneNumber phone = message.getRecipient().getPhoneNumber();
        return attemptDelivery(message, phone == null ? null : phone.getNumber());
    }
}
