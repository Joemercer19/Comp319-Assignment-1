package messaging;

public abstract class MessageProvider {
    private int CostInPence;
    private MessageProvider nextProvider;
    
    protected MessageProvider (int CostInPence, MessageProvider nextProvider ){
        if ( CostInPence < 0){
        throw new  IllegalArgumentException("Price cannot be negative");
        }
        this.nextProvider = nextProvider;
        this.CostInPence = CostInPence;
    }
    public MessageProvider getNextProvider(){
        return this.nextProvider;
    }
    public int getCostInPence(){
        return this.CostInPence;
    }
    public DeliveryResponse send (Message message){
        if (trySend(message)){
            return new DeliveryResponse(ResponseCode.OK, "Message sent successfully");
        }
        if (this.nextProvider != null){
            return this.nextProvider.send(message);
        }
        return new DeliveryResponse(ResponseCode.FAILED, "All providers failed to send the message");
    }
    protected abstract boolean trySend (Message message);

    

}
