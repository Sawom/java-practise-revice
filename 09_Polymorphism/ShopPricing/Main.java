public class Main {
    public static void main(String[] args){
        PriceCalculator calc = new PriceCalculator();
        System.out.println(calc.calculateTotal(500));
        System.out.println(calc.calculateTotal(500, 3));
        System.out.println(calc.calculateTotal(500, 3, 10));

        // Parent রেফারেন্সে Child অবজেক্ট (Runtime Polymorphism)
        Notification n1 = new EmailNotification();
        Notification n2 = new SmsNotification();

        n1.send("Order confirmed");
        n2.send("OTP: 4829");
    }
}
