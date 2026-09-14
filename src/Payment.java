public abstract class Payment {

    private final int id; // given to you - do not change
    private String payerName;
    private double amount;

    public Payment(int id, String payerName, double amount) {
        this.id = id;
        this.payerName = payerName;
        this.amount = amount;
    }

    public int getId() { return id; }
    public String getPayerName() { return payerName; }
    public double getAmount() { return amount; }

    // TODO 4: two abstract methods
    public abstract void pay();
    public abstract String provider();

    // This is version 1 of serviceFee. Already written for you.
    // The standard fee is 2% of the amount.
    public double serviceFee() {
        return amount * 0.02;
    }

    // TODO 5: OVERLOADING - second serviceFee, takes a rate
    public double serviceFee(double rate) {
        return amount * rate;
    }

    public void printReceipt() {
        // TODO 6: printf line
        System.out.printf("[%d] %-6s %-10s PHP %10.2f%n", id, provider(), payerName, amount);
        pay();
    }

    // Already written for you. Most children will simply inherit this.
    public void printThankYou() {
        System.out.println("  Thank you for your payment.");
    }
}
