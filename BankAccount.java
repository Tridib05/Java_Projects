import java.util.*;
class Account {
    String customerName;
    double balance;
    Account(String customerName, double balance) {
        this.customerName = customerName;
        this.balance = balance;
    }
    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }
    void withdraw(double amount) {
        if (amount > balance)
            System.out.println("Insufficient balance!");
        else {
            balance -= amount;
            System.out.println("Withdrew: " + amount);
        }
    }
    void displayBalance() {
        System.out.println(customerName + " - Current Balance: " + balance);
    }
}
public class BankAccount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter customer name: ");
        String name = sc.nextLine();
        Account acc = new Account(name, 0);
        while (true) {
            System.out.println("\n--- Banking Menu ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            switch (ch) {
                case 1 -> {
                    System.out.print("Enter amount: ");
                    double dep = sc.nextDouble();
                    acc.deposit(dep);
                }
                case 2 -> {
                    System.out.print("Enter amount: ");
                    double wd = sc.nextDouble();
                    acc.withdraw(wd);
                }
                case 3 -> acc.displayBalance();
                case 4 -> {
                    System.out.println("Thank you for banking with us!");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}
