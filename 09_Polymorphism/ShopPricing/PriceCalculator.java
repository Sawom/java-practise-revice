public class PriceCalculator {
    // Method Overloading (PriceCalculator)

    // only base price
    public double calculateTotal(double price){
        return price;
    }

    // base price + quantity
    public double calculateTotal(double price, double quantity){
        return price*quantity;
    }

    // base price + quantity + discount %
    public double calculateTotal(double price, double quantity, double discountPercent) {
        double subtotal = price * quantity;
        double discountAmount = subtotal * (discountPercent / 100.0);
        return subtotal - discountAmount;
    }
    
}
