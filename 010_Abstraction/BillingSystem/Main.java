public class Main {
    public static void main(String[] args) {
        // PaymentMethod p = new PaymentMethod("Test"); // ❌ Compile Error!

        PaymentMethod payment = new BkashPayment(1.85);
        payment.pay(1000);
        payment.printReceipt(1000);
    }
}
