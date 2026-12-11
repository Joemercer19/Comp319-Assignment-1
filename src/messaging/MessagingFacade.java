package messaging;

import java.util.Objects;

public class MessagingFacade {
    private final ProviderChainFactory factory;

    public MessagingFacade() {
        this(new ProviderChainFactory(true, true));
    }

    public MessagingFacade(ProviderChainFactory factory) {
        this.factory = Objects.requireNonNull(factory, "A provider factory is required");
    }

    public DeliveryResponse send(Message message) {
        Objects.requireNonNull(message, "A message is required");
        MessageProvider first = factory.createChain(message.getUrgency());
        return first.send(message);
    }
}
