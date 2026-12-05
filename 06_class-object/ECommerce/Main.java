package ECommerce;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("Product name: ");
        String productName = input.nextLine();
        System.out.println("Product price: ");
        double price = input.nextDouble();
        System.out.println("Product Quantity: ");
        double stockQuantity = input.nextDouble();

        Product newProduct = new Product(productName,price,stockQuantity);

        newProduct.displayProductInfo();

        System.out.println("Enter quantity you want to buy: ");
        int orderedQuantity = input.nextInt();
        newProduct.buyProduct(orderedQuantity);

        newProduct.displayProductInfo();
        input.close();
    }
}