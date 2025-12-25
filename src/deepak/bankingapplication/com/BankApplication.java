package deepak.bankingapplication.com;

import java.util.Scanner;

//Interface for banking operations
interface BankOperations {
 void deposit(double amount);
 void withdraw(double amount) throws InsufficientBalanceException;
 double checkBalance();
}

//Interface for customer-related operations
interface CustomerOperations {
 void showCustomerDetails();
}

//Custom Exception
class InsufficientBalanceException extends Exception {
 public InsufficientBalanceException(String message) {
     super(message);
 }
}

//BankAccount class implementing multiple interfaces
class BankAccount implements BankOperations, CustomerOperations {

 private int accountNumber;
 private String customerName;
 private double balance;

 // Constructor
 BankAccount(int accountNumber, String customerName, double balance) {
     this.accountNumber = accountNumber;
     this.customerName = customerName;
     this.balance = balance;
 }

 // Deposit method
 public void deposit(double amount) {
     if (amount <= 0) {
         System.out.println("Invalid deposit amount!");
     } else {
         balance += amount;
         System.out.println("Deposited Amount: " + amount);
     }
 }

 // Withdraw method
 public void withdraw(double amount) throws InsufficientBalanceException {
     if (amount > balance) {
         throw new InsufficientBalanceException("Insufficient balance!");
     }
     balance -= amount;
     System.out.println("Withdrawn Amount: " + amount);
 }

 // Check balance
 public double checkBalance() {
     return balance;
 }

 // Customer details
 public void showCustomerDetails() {
     System.out.println("Customer Name: " + customerName);
     System.out.println("Account Number: " + accountNumber);
 }
}

//Main class
public class BankApplication {
 public static void main(String[] args) {

     Scanner sc = new Scanner(System.in);

     System.out.print("Enter Account Number: ");
     int accNo = sc.nextInt();
     sc.nextLine(); // clear buffer

     System.out.print("Enter Customer Name: ");
     String name = sc.nextLine();

     System.out.print("Enter Initial Balance: ");
     double balance = sc.nextDouble();

     BankAccount account = new BankAccount(accNo, name, balance);

     account.showCustomerDetails();

     System.out.print("Enter amount to deposit: ");
     double depositAmount = sc.nextDouble();
     account.deposit(depositAmount);

     System.out.print("Enter amount to withdraw: ");
     double withdrawAmount = sc.nextDouble();

     try {
         account.withdraw(withdrawAmount);
     } catch (InsufficientBalanceException e) {
         System.out.println("Transaction Failed: " + e.getMessage());
     }

     System.out.println("Current Balance: " + account.checkBalance());
     System.out.println("Program End...");

     sc.close();
 }
}


