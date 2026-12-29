
class BankAccount {
    private String accountHolder;
    private double balance;

    // Constructor
    BankAccount(String name, double amount) {
        accountHolder = name;
        if (amount >= 0) {
            balance = amount;
        } else {
            balance = 0;
        }
    }

    // Accessor (Getter)
    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    // Mutator (Setter)
    public void setBalance(double amount) {
        if (amount >= 0) {
            balance = amount;
        } else {
            System.out.println("Invalid amount! Balance cannot be negative.");
        }
    }

    // Display details
    public void display() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
    }
}

// Driver class
public class Main {
    public static void main(String[] args) {

        BankAccount acc = new BankAccount("Shankar", 5000);

        System.out.println("Initial Account Details:");
        acc.display();

        System.out.println("\nTrying to set negative balance:");
        acc.setBalance(-1000);

        System.out.println("\nAccount Details After Invalid Update:");
        acc.display();

        System.out.println("\nSetting valid balance:");
        acc.setBalance(8000);
        acc.display();

        // Testing private field access
        // acc.balance = -500; // Not allowed because balance is private
    }
}
