public abstract  class  PaymentMethod {
    protected String providerName;

    public PaymentMethod(String providerName) {
        this.providerName = providerName;
    }

    // Concrete method (সবার জন্য কমন)
    public void printReceipt(double amount) {
        System.out.println("[" + providerName + "] Receipt generated for " + amount + " BDT");
    }

    // Abstract method (প্রতিটি child-কে নিজের মতো করে implement করতে হবে)
    public abstract void pay(double amount);
}
