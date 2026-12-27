package bersihku;

public class Customer {
    private String name;
    private String phone;
    private boolean member;

    public Customer(String name, String phone) throws InvalidInputException {
        this(name, phone, false);
    }

    public Customer(String name, String phone, boolean member) throws InvalidInputException {
        setName(name);
        setPhone(phone);
        this.member = member;
    }

    public String getName() { return name; }
    public String getPhone() { return phone; }
    public boolean isMember() { return member; }

    public void setName(String name) throws InvalidInputException {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidInputException("Customer name cannot be empty.");
        }
        this.name = name.trim();
    }

    public void setPhone(String phone) throws InvalidInputException {
        if (phone == null || !phone.trim().matches("[0-9+ -]{8,15}")) {
            throw new InvalidInputException("Enter a valid phone number (8–15 digits; spaces, + or - allowed).");
        }
        String digits = phone.replaceAll("\\D", "");
        if (digits.length() < 8 || digits.length() > 15) {
            throw new InvalidInputException("Phone number must contain 8–15 digits.");
        }
        this.phone = phone.trim();
    }

    public void setMember(boolean member) { this.member = member; }
}
