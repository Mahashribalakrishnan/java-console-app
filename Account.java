import java.util.ArrayList;

public class Account {
    private int accountNumber;
    private String name;
    private int pin;
    private double balance;
    private ArrayList<String> transactions;

    public Account(int accountNumber, String name, int pin, double balance) {
    this.accountNumber = accountNumber;
    this.name = name;
    this.pin = pin;
    this.balance = balance;
    this.transactions = new ArrayList<>();
}
    
public int getAccountNumber() {
    return accountNumber;
}
public boolean validatePin(int enteredPin) {
    return this.pin == enteredPin;
}

public void deposit(double amount) {
    if (amount <= 0) {
        System.out.println("Invalid deposit amount.");
        return;
    }

    balance += amount;
    transactions.add("Deposited: " + amount);
}

public void withdraw(double amount) throws InsufficientBalance {

    if (amount <= 0) {
        System.out.println("Invalid withdrawal amount.");
        return;
    }

    if (amount > balance) {
        throw new InsufficientBalance("Not enough balance.");
    }

    balance -= amount;
    transactions.add("Withdrawn: " + amount);
}

public double getBalance() {
    return balance;
}

public void showTransactions() {
    for (String t : transactions) {
        System.out.println(t);
    }
}

}