package Bank;

public class BankAccount {
    String accountNumber;
    double balance;

    BankAccount(String accNumber, double initialBalance){
        accountNumber = accNumber;
        balance = initialBalance;
    } 

    void displayAccountInfo(){
        System.out.println("\n--- Account Details ---");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Current Balance: " + balance + " BDT");
    }

}


