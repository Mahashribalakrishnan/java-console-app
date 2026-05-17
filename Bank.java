import java.util.HashMap;

public class Bank {

    private HashMap<Integer, Account> accounts;

    public Bank() {
        accounts = new HashMap<>();
    }

    public void createAccount(int accNo, String name, int pin, double balance) {

    if (accounts.containsKey(accNo)) {
        System.out.println("Account already exists.");
        return;
    }

    Account account = new Account(accNo, name, pin, balance);
    accounts.put(accNo, account);

    System.out.println("Account created successfully.");
}

public Account login(int accNo, int pin) {

    Account account = accounts.get(accNo);

    if (account == null) {
        System.out.println("Account not found.");
        return null;
    }

    if (!account.validatePin(pin)) {
        System.out.println("Incorrect PIN.");
        return null;
    }

    return account;
}
}