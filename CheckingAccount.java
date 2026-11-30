import java.util.Scanner;
import java.io.Serializable;

public class CheckingAccount implements HasMenu, Serializable {

  private static long serialVersionUID = 1L;
  protected double balance;
  private static Scanner input = new Scanner(System.in);

  // Default constructor
  public CheckingAccount() {
    balance = 0.0;
  } // end CheckingAccount() contructor

  // Constructor with starting balance
  public CheckingAccount(double balance) {
    this.balance = balance;
  } // end CheckingAccount() contructor

  // Main method for testing
  public static void main(String[] args) {
    CheckingAccount account = new CheckingAccount(500.00);
    account.start();
  } // end main()

  // Display menu and get selection
  public String menu() {
    System.out.println("\nChecking Account");
    System.out.println("0) Exit");
    System.out.println("1) Check Balance");
    System.out.println("2) Make a Deposit");
    System.out.println("3) Make a Withdrawal");

    System.out.print("Please enter (0-3):  ");

    return input.nextLine();
  } // end menu()

  // Run the account menu
  public void start() {
    boolean running = true;
    while (running) {

      String choice = menu();
      //getDouble(choice);

      if(choice.equals("0")) {
        running = false;
      } else if(choice.equals("1")) {
        checkBalance();
      } else if(choice.equals("2")) {
        makeDeposit();
      } else if(choice.equals("3")) {
        makeWithdrawal();
      } else {
        System.out.println("Invalid input, please enter one of the desired inputs.");
      } // end if else statements
    } // end while loop
  } // end start()

  // Get balance
  public double getBalance() {
    return balance;
  } // end getBalance()

  // Return formatted balance
  public String getBalanceString() {
    return String.format("$%,.2f", balance);
  } // end getBalanceString()

  // Set balance
  public void setBalance(double balance) {
    if (balance >= 0) {
      this.balance = balance;
    } else {
      System.out.println("Balance cannot be negative.");
    } // end if else statements
  } // end setBalance()

  // Display balance
  public void checkBalance() {
    System.out.println("Your current balance is: " + getBalanceString());
  }

  // Read a double from the user
  private double getDouble() {

    try {
      return Double.parseDouble(input.nextLine());
    } catch (NumberFormatException e) {
      System.out.println("Invalid number entered.");
      return 0.0;
    } // end try catch
  } // end getDouble

  // Deposit money
  public void makeDeposit() {
    System.out.print("Enter deposit amount: ");
    double amount = getDouble();

    if (amount > 0) {
      balance += amount;
      System.out.println("Deposit successful.");
      System.out.println("New balance: " + getBalanceString());
    } else {
      System.out.println("Deposit amount must be greater than zero.");
    } // end if else statements
  } // end makeDeposit()

  // Withdraw money
  public void makeWithdrawal() {
    System.out.print("Enter withdrawal amount: ");
    double amount = getDouble();

    if (amount <= 0) {
      System.out.println("Withdrawal amount must be greater than zero.");
    } else if (amount > balance) {
      System.out.println("Insufficient funds.");
    } else {
      balance -= amount;
      System.out.println("Withdrawal successful.");
      System.out.println("New balance: " + getBalanceString());
    } // end if else statements
  }  // end makeWithdrawal()
} // end CheckingAccount class

