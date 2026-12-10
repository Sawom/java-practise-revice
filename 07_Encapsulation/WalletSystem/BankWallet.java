public class BankWallet {
    private String ownerName;
    private double balance;

    public BankWallet(String ownerName, double initialBalance){
        this.ownerName = ownerName;

        if(initialBalance>=0){
            this.balance = initialBalance;
        }else{
            this.balance = 0;
        }
    }

    // Getter for ownerName
    public String getOwnerName(){
        return ownerName;
    }

    // Setter for ownerName
    public void setOwnerName(String ownerName){
        if(ownerName !=null && !ownerName.isBlank() ){
            this.ownerName = ownerName;
        }
    }

    // Getter for balance (just read the value)
    public double getBalance() {
        return balance;
    }

    public void addMoney(double amount){
        if(amount > 0){
            this.balance = this.balance +  amount;
            System.out.println("Added: " + amount + " | New Balance: " + this.balance);
        }else{
            System.out.println("Invalid amount! Must be greater than 0.");
        }
    }

}
