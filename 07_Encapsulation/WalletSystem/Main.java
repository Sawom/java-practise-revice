import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.print("Enter owner name: ");
        String name = input.nextLine();
        System.out.print("Enter initial balance: ");
        double initialBalance = input.nextDouble();
        BankWallet wallet = new BankWallet(name, initialBalance);

        System.out.println("Owner: " + wallet.getOwnerName());
        System.out.print("Enter amount to add: ");
        double amount = input.nextDouble();
        wallet.addMoney(amount);   // negative dile BankWallet nijei reject korbe

        System.out.println("Current Balance: " + wallet.getBalance());

        input.close();
    }
}
