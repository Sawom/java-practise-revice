package ECommerceConsoleApp;

public class Product {
    String productName;
    double price, stockQuantity, bill;

    Product(String productName, double price, double stockQuantity){
        this.productName = productName;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    void buyProduct(int orderedQuantity){
        if(orderedQuantity <= stockQuantity){
            stockQuantity = stockQuantity - orderedQuantity; 
            bill = price * orderedQuantity;
            System.out.println("Total bill: " +bill + "BDT");
        }
        if(orderedQuantity > stockQuantity){
            System.out.println("Sorry, not enough stock available!");
        }
    }

    void restockProduct(int addQuantity){
        stockQuantity = stockQuantity + addQuantity;
        System.out.println("Updated stock = " + stockQuantity);
    }

    void displayProductInfo(){
        System.out.println("\n--- Product Details ---");
        System.out.println("Product name: " + productName);
        System.out.println("Price: " + price);
        System.out.println("StockQuantity " + stockQuantity);
        System.out.println("Present Quantity: " + stockQuantity);
    }

}
