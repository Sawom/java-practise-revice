// Custom Unchecked Exception (Service/API layer-এর জন্য সবচেয়ে কমন)
class InsufficientBalanceException extends RuntimeException {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

class WalletService {
    private double balance = 500.0;

    // throws এখানে ঐচ্ছিক (RuntimeException বলে), তবে পরিষ্কার বোঝাতে চাইলে রাখা যায়
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0");
        }
        if (amount > balance) {
            throw new InsufficientBalanceException("Balance is too low. Available: " + balance);
        }
        balance -= amount;
        System.out.println("Withdrawn: " + amount + ", Remaining: " + balance);
    }
}

public class CustomException {
    public static void main(String[] args) {
        WalletService wallet = new WalletService();

        try {
            wallet.withdraw(1200.0);
        } catch (InsufficientBalanceException ex) {
            System.out.println("Business error: " + ex.getMessage());
        } catch (IllegalArgumentException ex) {
            System.out.println("Validation error: " + ex.getMessage());
        }
    }
}