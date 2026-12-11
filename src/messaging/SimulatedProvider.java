package messaging;

/** Shared console simulation for providers that send to a contact address. */
public abstract class SimulatedProvider extends MessageProvider {
    private final String name;
    private final boolean available;

    protected SimulatedProvider(String name, MessageProvider next, int costInPence,
                                boolean available) {
        super(costInPence, next);
        this.name = name;
        this.available = available;
    }

    protected boolean attemptDelivery(Message message, String destination) {
        if (destination == null) {
            System.out.println(name + " skipped: missing contact detail");
            return false;
        }
        if (!available) {
            System.out.println(name + " failed: service unavailable");
            return false;
        }
        System.out.printf("%s sent \"%s\" to %s (%dp)%n",
                name, message.getText(), destination, getCostInPence());
        return true;
    }
}
