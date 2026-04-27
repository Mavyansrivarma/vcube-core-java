import java.util.Scanner;
class BankAccount{
    private String accountHolderName;
    private int accountNumber;
    protected double balance;
    BankAccount(String accountHolderName , int accountNumber , double balance){
        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    String getAccountHolderName(){
        return this.accountHolderName;
    }
    int getAccountNumber(){
        return this.accountNumber;
    }
    double getBalance(){
        return this.balance;
    }
    void deposit(int amount){
        this.balance += amount;
        System.out.println("Balance after deposit : " + this.balance);
    }
    void deposit(int amount ,String str){
        this.balance += amount;
        System.out.println("Balance after deposit : " + this.balance + "( " + str +" )");
    }
    void withdraw(int amount){
        if(amount > balance){
            System.out.println("Insufficient funds!!!");
        }
        else if(amount <= 0){
            System.out.println("Amount is invalid!!!");
        }
        else{
            this.balance -= amount;
            System.out.println("Balance after withdrawn : "+ this.balance);
        }
    }
    void displayAccountDetails(){
        System.out.println("Name : "+this.accountHolderName);
        System.out.println("Account number : "+this.accountNumber);
        System.out.println("Balance : "+ this.balance);
    }
}
class SavingsAccount extends BankAccount{
    int intrestRate;
    SavingsAccount(String name ,int accno ,double balance,int intrestRate){
        super(name,accno,balance);
        this.intrestRate = intrestRate;
    }
    void claculateIntrest(){
        double intrest = balance * intrestRate / 100;
        balance = balance + intrest;
        System.out.println("Intest amount : "+intrest);
        System.out.println("balance after Intrest : "+balance);
    }
}
class CurrentAccount extends BankAccount{
    int overdraftlimit;
    CurrentAccount(String name,int accno,double balance,int overdraftlimit){
        super(name,accno,balance);
        this.overdraftlimit = overdraftlimit;
    }
    void withdraw(int amount){
        if(amount > balance + overdraftlimit){
            System.out.println("Insufficient funds!!!");
        }
        else if(amount <= 0){
            System.out.println("Amount is invalid!!!");
        }
        else{
            this.balance -= amount;
            System.out.println("Balance after withdrawn : "+ this.balance);
        }
    }
}
public class Bank{
    public static void main(String[]args){
        Scanner s = new Scanner(System.in);

        System.out.println("enter the name of the account holder : ");
        String accountHolderName = s.nextLine();

        System.out.println("enter the account number : ");
        int accountNumber = s.nextInt();

        System.out.println("enter the balance : ");
        double balance = s.nextDouble();

        SavingsAccount save = new SavingsAccount(accountHolderName,accountNumber,balance,5);
        CurrentAccount current = new CurrentAccount(accountHolderName,accountNumber,balance,2000);
        
        save.displayAccountDetails();

        System.out.println("----- Savings Account -----");

        System.out.println("enter the depisit amount : ");
        int amount = s.nextInt();
        save.deposit(amount);
        save.deposit(5000,"gift");

        System.out.println("enter the withdrawan amount : ");
        int amount_w = s.nextInt();
        save.withdraw(amount_w);
        save.claculateIntrest();
        save.displayAccountDetails();
        System.out.println("-----------------------------");

        System.out.println("----- Current Account -----");

        System.out.println("enter the amount to deposit : ");
        int a = s.nextInt();
        current.deposit(a);

        System.out.println("enter the amount to withdraw : ");
        int b = s.nextInt();
        current.withdraw(b);

        current.displayAccountDetails();
        System.out.println("------------------------------");

    }
}
