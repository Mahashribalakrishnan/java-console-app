import java.util.Scanner;

public class Main {
    private static Bank bank = new Bank();
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n1. Create Account");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter PIN: ");
                    int pin = sc.nextInt();

                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();

                    bank.createAccount(accNo, name, pin, balance);
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    int loginAcc = sc.nextInt();

                    System.out.print("Enter PIN: ");
                    int loginPin = sc.nextInt();

                    Account user = bank.login(loginAcc, loginPin);

                    if (user != null) {
                        userMenu(user, sc);
                    }
                    break;

                case 3:
                    System.out.println("Thank you!");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
    public static void userMenu(Account user, Scanner sc) {

    while (true) {

        System.out.println("\n1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Check Balance");
        System.out.println("4. View Transactions");
        System.out.println("5. Logout");

        int choice = sc.nextInt();

        try {

            switch (choice) {

                case 1:
                    System.out.print("Enter amount: ");
                    double deposit = sc.nextDouble();
                    user.deposit(deposit);
                    break;

                case 2:
                    System.out.print("Enter amount: ");
                    double withdraw = sc.nextDouble();
                    user.withdraw(withdraw);
                    break;

                case 3:
                    System.out.println("Balance: " + user.getBalance());
                    break;

                case 4:
                    user.showTransactions();
                    break;

                case 5:
                    return;

                default:
                    System.out.println("Invalid choice.");
            }

        } catch (InsufficientBalance e) {
            System.out.println(e.getMessage());
        }
    }
}
}