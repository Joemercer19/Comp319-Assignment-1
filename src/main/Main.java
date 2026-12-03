package main;
import messaging.PhoneNumber;
import messaging.EmailAddress;
import messaging.PostalAddress;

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
    }
    

}