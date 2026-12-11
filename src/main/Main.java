package main;

import messaging.*;

public class Main {
    public static void main(String[] args) {
        PostalAddress address = new PostalAddress("12 High Street", "Widnes", "WA8 5BZ");
        User joe = new User(new PhoneNumber("07700900123"),
                new EmailAddress("joe@example.com"), address);
        System.out.printf("Postal address: %s, %s, %s%n", address.getAddressLine(),
                address.getCity(), address.getPostalCode());

        Message urgent = new Message("Your delivery is outside", Urgency.URGENT, joe);
        Message normal = new Message("Your order is ready", Urgency.NORMAL, joe);

        MessagingFacade usualService = new MessagingFacade();
        MessagingFacade backupOnly = new MessagingFacade(new ProviderChainFactory(false, true));
        MessagingFacade allOffline = new MessagingFacade(new ProviderChainFactory(false, false));

        demonstrate("Urgent: primary succeeds", usualService, urgent, ResponseCode.OK);
        demonstrate("Urgent: backup succeeds", backupOnly, urgent, ResponseCode.OK);
        demonstrate("Normal: primary succeeds", usualService, normal, ResponseCode.OK);
        demonstrate("Normal: backup succeeds", backupOnly, normal, ResponseCode.OK);
        demonstrate("Both email services unavailable", allOffline, normal, ResponseCode.FAILED);

        User emailOnly = new User(null, joe.getEmailAddress(), null);
        Message missingPhone = new Message("Your delivery is outside", Urgency.URGENT, emailOnly);
        demonstrate("Urgent: no phone number", usualService, missingPhone, ResponseCode.FAILED);

        expectInvalid("Phone number", () -> new PhoneNumber("hello"));
        expectInvalid("Email address", () -> new EmailAddress("joe@@example.com"));
        expectInvalid("Postcode", () -> new PostalAddress("12 High Street", "Widnes", "HELLO"));
        expectInvalid("Empty message", () -> new Message(" ", Urgency.NORMAL, joe));
    }

    private static void demonstrate(String title, MessagingFacade service,
                                    Message message, ResponseCode expected) {
        System.out.println("\n" + title);
        DeliveryResponse result = service.send(message);
        System.out.println(result.getCode() + " - " + result.getDescription());
        if (result.getCode() != expected) {
            throw new IllegalStateException("Unexpected result for " + title);
        }
    }

    private static void expectInvalid(String title, Runnable example) {
        try {
            example.run();
        } catch (IllegalArgumentException expected) {
            System.out.println(title + " rejected: " + expected.getMessage());
            return;
        }
        throw new IllegalStateException(title + " should have been rejected");
    }
}
