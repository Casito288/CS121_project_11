public class SavingsAccount extends CheckingAccount {

  private static long serialVersionUID = 1L;
  private double interestRate;

  // Default constructor
  public SavingsAccount() {
    super();
    interestRate = 0.01;
  } // end SavingsAccount() contructor

  // Constructor with balance and interest rate
  public SavingsAccount(double balance, double interestRate) {
    super(balance);
    this.interestRate = interestRate;
  } // end SavingsAccount() constructor

  // Main method for testing
  public static void main(String[] args) {
    SavingsAccount account = new SavingsAccount(1000.00, 0.05);
    System.out.println("Starting balance: " + account.getBalanceString());
    account.calcInterest();
    System.out.println("Balance after interest: " + account.getBalanceString());
  } // end main()s

  // Calculate and add interest
  public void calcInterest() {
    double interest = getBalance() * interestRate;
    setBalance(getBalance() + interest);
    System.out.println("Interest added: " +  String.format("$%,.2f", interest));
  } // end calcInterest()

  // Set interest rate
  public void setInterestRate(double interestRate) {
    if (interestRate >= 0) {
      this.interestRate = interestRate;
    } else {
      System.out.println("Interest rate cannot be negative.");
    } // end if else statement
  } // end setInterestRate()

  // Get interest rate
  public double getInterestRate() {
    return interestRate;
  } // end getInterestRate()
} // end SavingsAccount class

