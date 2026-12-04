package messaging;

public class User {
    private PhoneNumber phoneNumber;
    private EmailAddress emailAddress;
    private PostalAddress postalAddress;

    public User(PhoneNumber phoneNumber, EmailAddress emailAddress, PostalAddress postalAddress) {
        this.phoneNumber = phoneNumber;
        this.emailAddress = emailAddress;
        this.postalAddress = postalAddress;
    }
    public PhoneNumber getPhoneNumber() {
        return this.phoneNumber;
    }
    public EmailAddress getEmailAddress() { 
        return this.emailAddress;
    }
    public PostalAddress getPostalAddress() {
        return this.postalAddress;
    }
}
