import java.util.Scanner;
class BankAccount {
 private String accountNumber;
 private String accountHolder;
 private double balance;
 public BankAccount(String accountNumber, String
accountHolder, double initialBalance) {
 this.accountNumber = accountNumber;
 this.accountHolder = accountHolder;
 this.balance = initialBalance;
 }
 public void performAction(int choice, Scanner sc) {
 switch (choice) {
 case 1: // Deposit
 System.out.print("Enter amount to deposit: ")
 double depositAmount = sc.nextDouble();
 if (depositAmount > 0) {
 balance += depositAmount;
 System.out.println("Deposited:depositAmount);
 } else {
 System.out.println("Invalid amount!");
 }
 break;
 case 2: // Withdraw
 System.out.print("Enter amount to withdraw:
");
 double withdrawAmount = sc.nextDouble();
 if (withdrawAmount > 0 &&
withdrawAmount <= balance) {
 balance -= withdrawAmount;
 System.out.println("Withdrawn: ₹" +
withdrawAmount);
 } else if (withdrawAmount > balance) {
 System.out.println("Insufficient balance!");
 } else {
 System.out.println("Invalid amount!");
 }
 break;
 case 3: // Display account
 display();
 break;
 default:
 System.out.println("Invalid action!");
 }
 }
 private void display() {
 System.out.println("Account Number: " +
accountNumber);
 System.out.println("Account Holder: " +
accountHolder);
 System.out.println("Balance: ₹" + balance);
 }
}
public class BankApp {
 public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 System.out.print("Enter account number: ");
 String accNum = sc.nextLine();
 System.out.print("Enter account holder name: ");
 String accHolder = sc.nextLine();
 System.out.print("Enter initial balance: ");
 double initialBalance = sc.nextDouble();
 BankAccount account = new
BankAccount(accNum, accHolder, initialBalance);
 int choice;
 do {
 System.out.println("\n=== BANK MENU ===");
 System.out.println("1. Deposit");
 System.out.println("2. Withdraw");
 System.out.println("3. Display Account
Details");
 System.out.println("4. Exit");
 System.out.print("Enter your choice: ");
 choice = sc.nextInt();
 if (choice != 4) {
 account.performAction(choice, sc);
 } else {
 System.out.println("Thank you for banking
with us!");
 }
 } while (choice != 4);
 }
}