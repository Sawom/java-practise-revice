public class BkashPayment extends PaymentMethod {
    private double feePercent;

    public BkashPayment(double feePercent) {
        super("bKash");
        this.feePercent = Math.max(0, feePercent);
    }

    @Override
    public void pay(double amount) {
        double total = amount + (amount * feePercent / 100.0);
        System.out.println("Paid " + total + " BDT via bKash (base: " + amount + ")");
    }
}