package GatewaySystem;

public class BkashGateway implements PaymentGateway, Refundable {

    @Override
    public void charge(double amount) {
        logAttempt(amount);
        System.out.println("Charged " + amount + " via bKash");
    }

    @Override
    public void refund(String transactionId, double amount) {
        System.out.println("Refunded " + amount + " for Txn: " + transactionId);
    }
}