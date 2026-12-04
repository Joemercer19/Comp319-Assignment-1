package messaging;

public class CSoftSmsProvider extends MessageProvider {
    public CSoftSmsProvider(MessageProvider nextProvider, int CostInPence){
        super(CostInPence, nextProvider);
    }
    @Override 
    public boolean trySend(Message message){
        if (message.getRecipient().getPhoneNumber() == null){
            return false;
        }
        System.out.println("CSoft SMS: sending " + message.getText() + "your order is ready to collect " + message.getRecipient().getPhoneNumber().getNumber());
        return true;
    }
    
}
