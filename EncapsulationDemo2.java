import java.util.Scanner;
class Bank{
    private String name;
    private int accountNumber;
    private double balance;
    public Bank(String name,int accountNumber,double balance){
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    public String getName(){
        return name;
    }
    public int getAccountNumber(){
        return accountNumber;
    }
    public double getBalance(){
        return balance;
    }
    public void deposit(double amount){
        if(amount <= 0){
            System.out.println("Incorrect amount!!!");
        }
        else{
            balance += amount;
            System.out.println("Balance : "+balance);
        }
    }
    public void withdraw(double amount){
        if (amount <= 0){
            System.out.println("Incorrect amount!!!");
        }
        else if(balance < amount){
            System.out.println("Insufficient balance!!!");
        }
        else{
            balance = balance - amount;
            System.out.println("Balance : "+balance);
        }
    }
}

public class EncapsulationDemo2{
    public static void main(String [] args){
        Scanner scan = new Scanner(System.in);

        System.out.println("Account holder name : ");
        String name = scan.nextLine();

        System.out.println("Enter account number : ");
        int accountNumber = scan.nextInt();

        System.out.println("enter the balance : ");
        double balance = scan.nextDouble();

        Bank bank = new Bank(name,accountNumber,balance);
        System.out.println("-----Account Details-----");
        System.out.println("Name : "+bank.getName());
        System.out.println("Account Number : "+bank.getAccountNumber());
        System.out.println("Balance : "+bank.getBalance());
        System.out.println("-------------------------");

        System.out.println("deposit amount : ");
        double depo = scan.nextDouble();
        bank.deposit(depo);

        System.out.println("enter the amount to withdraw : ");
        double wit = scan.nextDouble();
        bank.withdraw(wit);

        scan.close();
    }
}