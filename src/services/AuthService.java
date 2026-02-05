package services;

public class AuthService {
    // Simple authentication service
    public boolean authenticateCustomer(String accountNumber, String pin) {
        // Accept these test accounts
        return (accountNumber.equals("1001") && pin.equals("1234")) ||
                (accountNumber.equals("1002") && pin.equals("5678")) ||
                (accountNumber.equals("TEST") && pin.equals("0000"));
    }

    public boolean authenticateTechnician(String techId, String password) {
        return techId.equals("TECH") && password.equals("admin");
    }
}