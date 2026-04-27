import java.util.*;

class BankAccount {
    String name;
    int accountNumber;
    double balance;
    BankAccount(String name, int accountNumber, double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    void deposit(double amount) {
        this.balance += amount;
    }
    void withdraw(double amount) {
        if (amount > this.balance) {
            System.out.println("Insufficient balance!!! Current balance: " + this.balance);
        } else {
            this.balance -= amount;
        }
    }
    void interest() {
        int rate = 5;
        this.balance = this.balance + (this.balance * rate) / 100;
    }
    void displayDetails() {
        System.out.println("Name: " + this.name);
        System.out.println("Account Number: " + this.accountNumber);
        System.out.println("Balance: " + this.balance);
    }
}
public class OopsBasics4 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter name:");
        String name = s.nextLine();
        System.out.println("Enter account number:");
        int acc = s.nextInt();
        System.out.println("Enter balance:");
        double bal = s.nextDouble();
        BankAccount account = new BankAccount(name, acc, bal);
        System.out.println("Enter deposit amount:");
        account.deposit(s.nextDouble());
        System.out.println("Enter withdraw amount:");
        account.withdraw(s.nextDouble());
        account.interest();
        account.displayDetails();
    }
}