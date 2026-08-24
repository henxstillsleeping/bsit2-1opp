public class Account {

    // Fields are PRIVATE — no one outside can touch them directly.
    private final String owner;
    private double balance;

    // Constructor
    public Account(String owner, double openingBalance) {
        this.owner = owner;

        // TODO 1
        if (openingBalance >= 0) {
            this.balance = openingBalance;
        } else {
            this.balance = 0;
        }
    }

    // TODO 2
    public String getOwner() {
        return owner;
    }

    // TODO 3
    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        // TODO 4
        if (amount <= 0) {
            System.out.println("Invalid amount.");
            return;
        }

        balance += amount;
        System.out.println("Deposited " + amount +
                ". New balance: " + balance);
    }

    public void withdraw(double amount) {
        // TODO 5
        if (amount <= 0) {
            System.out.println("Invalid amount.");
            return;
        }

        // TODO 6
        if (amount > balance) {
            System.out.println("Insufficient funds.");
            return;
        }

        balance -= amount;
        System.out.println("Withdrawn " + amount +
                ". New balance: " + balance);
    }
}