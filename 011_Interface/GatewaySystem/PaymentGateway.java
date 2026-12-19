package GatewaySystem;

public interface PaymentGateway {
    void charge(double amount);

    default void logAttempt(double amount) {
        System.out.println("Attempting payment of " + amount + " BDT");
    }
}

interface Refundable {
    void refund(String transactionId, double amount);
}