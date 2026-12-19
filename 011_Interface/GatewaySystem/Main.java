package GatewaySystem;

public class Main {
    public static void main(String[] args) {
        PaymentGateway gateway = new BkashGateway();
        gateway.charge(1200);

        // Refund ক্যাপাবিলিটি আলাদা কন্ট্রাক্টে
        Refundable refundable = (Refundable) gateway;
        refundable.refund("TXN-9981", 1200);
    }
}