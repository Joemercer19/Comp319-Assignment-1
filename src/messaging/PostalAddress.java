package messaging;

public class PostalAddress {
    private String addressLine;
    private String city;
    private String postalCode;

    public PostalAddress(String addressLine, String city, String postalCode) {
        if (addressLine == null || addressLine.isBlank()) {
            throw new IllegalArgumentException("Invalid postal address");
        }
        this.addressLine = addressLine;

        if (city == null || city.isBlank()) {
            throw new IllegalArgumentException("Invalid city");
        }
       
        this.city = city;

        if (postalCode == null || postalCode.isBlank()) {
            throw new IllegalArgumentException("Invalid postal code");
        }
        if (postalCode.length() < 5 || postalCode.length() > 10) {
            throw new IllegalArgumentException("Invalid postal code");
        }
        String ending = postalCode.substring(postalCode.length() - 3);
        if (!ending.matches("[0-9][A-Za-z]{2}")) {
            throw new IllegalArgumentException("Invalid postal code");
        }
        String start = postalCode.substring(0, postalCode.length() - 3).strip();
        if (!start.matches("[A-Za-z0-9 ]+")) {
            throw new IllegalArgumentException("Invalid postal code");
        }
        if (!start.matches("[A-Za-z]{1}[0-9]{2}")){
            throw new IllegalArgumentException("Invalid postal code");
        }
            this.postalCode = postalCode;
    }
    public String getAddressLine() {
        return this.addressLine;
    }

    public String getCity() {
        return this.city;
    }
    public String getPostalCode() {
        return this.postalCode;
    }
}