package main;
import messaging.PhoneNumber;
import messaging.EmailAddress;
import messaging.PostalAddress;
import messaging.ResponseCode;
import messaging.User;
import messaging.DeliveryResponse;

public class Main {
    public static void main (String args[]) {
        PhoneNumber samplePhone = new PhoneNumber ("07783452090");
        System.out.println(samplePhone.getNumber());
        
        EmailAddress sampleEmail = new EmailAddress("Joe@example.com");
        System.out.println(sampleEmail.getEmail());
        
        PostalAddress sampleAddress = new PostalAddress("33 Hampton Drive", "Widnes", "WA8 5BZ");
        System.out.println(sampleAddress.getAddressLine());
        System.out.println(sampleAddress.getCity());
        System.out.println(sampleAddress.getPostalCode());
   
     User sampleUser = new User(samplePhone, sampleEmail, sampleAddress);
     System.out.println(sampleUser.getPhoneNumber().getNumber());
     System.out.println(sampleUser.getEmailAddress().getEmail());
     System.out.println(sampleUser.getPostalAddress().getAddressLine());    

     DeliveryResponse sampleResponse = new DeliveryResponse(ResponseCode.FAILED, "All providers failed");
     System.out.println(sampleResponse.getCode());
     System.out.println(sampleResponse.getDescription());
    }
}