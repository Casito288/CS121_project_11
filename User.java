import java.io.Serializable;
import java.util.Scanner;

public abstract class User implements HasMenu, Serializable {

  private static long serialVersionUID = 1L;
  protected String userName;
  protected String PIN;
  protected Scanner input = new Scanner(System.in);

    // Login by asking for username and PIN
    public boolean login() {

      System.out.print("Enter username: ");
      String username = input.nextLine();

      System.out.print("Enter PIN: ");
      String pin = input.nextLine();

      return login(username, pin);
  } // end login()

  // Login using provided username and PIN
  public boolean login(String userName, String PIN) {
    return this.userName.equals(userName) && this.PIN.equals(PIN);
  } // end login()

  // Set username
  public void setUserName(String userName) {
    this.userName = userName;
  } // end setUserName()

  // Get username
  public String getUserName() {
    return userName;
  } // end getUserName()

  // Set PIN
  public void setPIN(String PIN) {
    this.PIN = PIN;
  } // end setPIN

  // Get PIN
  public String getPIN() {
    return PIN;
  } // end getPIN()

  // Abstract method for reports
  public abstract String getReport();

  // Abstract menu methods inherited from HasMenu
  public abstract String menu();
  public abstract void start();
} // end User class

