package messaging;
public class EmailAddress {
    private String email;
    public EmailAddress(String email){
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Invalid email address");
        }
        for (int i = 0; i < email.length(); i++) {
            if (Character.isWhitespace(email.charAt(i))) {
                throw new IllegalArgumentException("Invalid email address");
            }
        }
        if (email.indexOf("@") <= 0 || email.indexOf("@") != email.lastIndexOf("@") || email.indexOf("@") == email.length() -1 ) {
            throw new IllegalArgumentException("Invalid email address");
        }
        String domain = email.substring(email.indexOf("@") +1);
        if (domain.indexOf(".") <=0 || domain.lastIndexOf(".") == domain.length() -1 || domain.contains("..")) {
            throw new IllegalArgumentException("Invalid email address");
        }
        this.email = email;
    }
    public String getEmail() {
        return this.email;
    }
}