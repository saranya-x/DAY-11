import java.util.Scanner;
class BankAccount {
    String name;
    long accountNumber;
    double balance;
    BankAccount(String name, long accountNumber, double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    void display() {
        System.out.println("Customer Name: " + name);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}
class SavingsAccount extends BankAccount {

    SavingsAccount(String name, long accountNumber, double balance) {
        super(name, accountNumber, balance);
    }
    void calculateInterest() {
        double interest = balance * 5 / 100;
        System.out.println("Account Type: Savings");
        System.out.println("Interest: " + interest);
        System.out.println("Final Balance: " + (balance + interest));
    }
}
class CurrentAccount extends BankAccount {
    CurrentAccount(String name, long accountNumber, double balance) {
        super(name, accountNumber, balance);
    }
    void calculateInterest() {
        double interest = balance * 2 / 100;
        System.out.println("Account Type: Current");
        System.out.println("Interest: " + interest);
        System.out.println("Final Balance: " + (balance + interest));
    }
}
public class Bank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Account Number: ");
        long accNo = sc.nextLong();
        System.out.print("Enter Balance: ");
        double balance = sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter Account Type: ");
        String type = sc.nextLine();

        if (type.equalsIgnoreCase("Savings")) {
            SavingsAccount sa =
                new SavingsAccount(name, accNo, balance);
            sa.display();
            sa.calculateInterest();
        }
        else if (type.equalsIgnoreCase("Current")) {
            CurrentAccount ca =
                new CurrentAccount(name, accNo, balance);
            ca.display();
            ca.calculateInterest();
        }
        else {
            System.out.println("Invalid Account Type!");
        }
        sc.close();
    }
}
