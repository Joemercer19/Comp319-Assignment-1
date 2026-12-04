package messaging;

public class DeliveryResponse {
    private ResponseCode Code;
    private String Description;
public DeliveryResponse(ResponseCode Code, String Description){
    if (Code == null){
        throw new IllegalArgumentException("Response code cannot be null");
    }
    if (Description == null || Description.isBlank()){
        throw new IllegalArgumentException("invalid description");
    }
    this.Code = Code;
    this.Description = Description;

}
public ResponseCode getCode(){
    return this.Code;

}
public String getDescription(){
    return this.Description;
}

}
