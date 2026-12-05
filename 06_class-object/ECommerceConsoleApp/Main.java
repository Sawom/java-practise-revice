package ECommerceConsoleApp;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Product Name: ");
        String productName = input.nextLine();

        System.out.print("Enter Product Price: ");
        double price = input.nextDouble();

        System.out.print("Enter Initial Stock Quantity: ");
        double stockQuantity = input.nextDouble();

        Product myProduct = new Product(productName, price, stockQuantity);

        while (true) {
            System.out.println("\n========= E-Commerce Menu =========");
            System.out.println("1. Buy Product");
            System.out.println("2. Restock Product");
            System.out.println("3. Show Product Details");
            System.out.println("4. Exit");
            System.out.print("Choose an option (1-4): ");

            int choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter quantity to buy: ");
                    int buyQty = input.nextInt();
                    myProduct.buyProduct(buyQty);
                    break;

                case 2:
                    System.out.print("Enter quantity to restock: ");
                    int restockQty = input.nextInt();
                    myProduct.restockProduct(restockQty);
                    break;

                case 3:
                    myProduct.displayProductInfo();
                    break;

                case 4:
                    System.out.println("Exiting... Thank you!");
                    input.close();
                    return;

                default:
                    System.out.println("Invalid option! Please choose between 1 and 4.");
            }
        }
    }
}