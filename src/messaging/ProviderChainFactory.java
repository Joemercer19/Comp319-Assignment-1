package messaging;

public class ProviderChainFactory {
    private final boolean primaryAvailable;
    private final boolean backupAvailable;

    public ProviderChainFactory(boolean primaryAvailable, boolean backupAvailable) {
        this.primaryAvailable = primaryAvailable;
        this.backupAvailable = backupAvailable;
    }

    public MessageProvider createChain(Urgency urgency) {
        if (urgency == Urgency.URGENT) {
            MessageProvider backup = new BackupSmsProvider(null, 6, backupAvailable);
            return new CSoftSmsProvider(backup, 10, primaryAvailable);
        }
        if (urgency == Urgency.NORMAL) {
            MessageProvider backup = new BackupEmailProvider(null, 2, backupAvailable);
            return new PrimaryEmailProvider(backup, 1, primaryAvailable);
        }
        throw new IllegalArgumentException("Unknown urgency");
    }
}
