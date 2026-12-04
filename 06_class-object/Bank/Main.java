package Bank;

import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Account Number: ");
        String accountNumber = input.nextLine();

        System.out.print("Enter Initial Balance: ");
        double balance = input.nextDouble();

        // ইউজার যে ইনপুটগুলো দিল, সেকগুলো কনস্ট্রাক্টরের ভেতরে পাস করে অবজেক্ট তৈরি করা হলো
        BankAccount newAccount = new BankAccount(accountNumber, balance);
        newAccount.displayAccountInfo();
        input.close();
    }
}
