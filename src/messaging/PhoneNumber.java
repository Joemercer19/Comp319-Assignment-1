package messaging;

public class PhoneNumber {
        private String number;
        public PhoneNumber(String number){
            if (number == null || number.isBlank()){
                throw new IllegalArgumentException("Invalid phone number");
            }
            if (!number.matches("[+]?[0-9]{10,15}")){
                throw new IllegalArgumentException("Invalid phone number");
            }
            this.number = number;
        }
        public String getNumber() {
            return this.number;
        }
    }
    
