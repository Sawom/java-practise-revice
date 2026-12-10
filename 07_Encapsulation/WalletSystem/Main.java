public class Main {
    public static void main(String[] args){
        BankWallet wallet = new BankWallet("Saom", 1000);

        System.out.println("Owner: " + wallet.getOwnerName());
        wallet.addMoney(500);   // ✅ Valid -> Balance becomes 1500
        wallet.addMoney(-200);  // ❌ Rejected by validation
        System.out.println("Current Balance: " + wallet.getBalance());
    }
}
