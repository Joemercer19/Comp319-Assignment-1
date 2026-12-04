package messaging;

public abstract class MessageProvider {
    private int CostInPence;
    private MessageProvider nextProvider;
    
    protected MessageProvider (int CostInPence, MessageProvider nextProvider ){
        if ( CostInPence < 0){
        throw new  IllegalArgumentException("Price cannot be negative");
        }
        this.CostInPence = CostInPence;
    }

    public int getCostInPence(){
        return this.CostInPence;
    }
    protected abstract boolean trySend (Message message);

    

}
