# CS121 Project 10 'Bank on it part 1'

## UML diagram
```mermaid
classDiagram

class HasMenu {
    <<interface>>
    +menu() String
    +start() void
}

class CheckingAccount {
    #balance: double
    +CheckingAccount()
    +CheckingAccount(balance)
    +main() void$
    +menu() String
    +start() void
    +getBalance() double
    +getBalanceString() String
    +setBalance(balance) void
    +checkBalance() void
    -getDouble() double
    +makeDeposit() void
    +makeWithdrawal() void
}

class User {
    <<abstract>>
    #userName: String
    #PIN: String
    +login() boolean
    +login(userName, PIN) boolean
    +setUserName(userName) void
    +getUserName() String
    +setPIN(PIN) void
    +getPIN() String
    +getReport() String*
    +menu() String*
    +start() void*
}

class SavingsAccount {
    -interestRate: double
    +SavingsAccount()
    +SavingsAccount(balance, interestRate)
    +main() void$
    +calcInterest() void
    +setInterestRate(interestRate) void
    +getInterestRate() double
}

class Customer {
-checking: CheckingAccount
    -savings: SavingsAccount
    +Customer()
    +Customer(userName, PIN)
    +main() void$
    +menu() String
    +start() void
    +changePin() void
    +getReport() String
}

HasMenu <|-- CheckingAccount
HasMenu <|-- User
CheckingAccount <|-- SavingsAccount
User <|-- Customer
Customer *-- CheckingAccount
Customer *-- SavingsAccount
```

## HasMenu{}
```
  String menu()
  void start()
```

### String menu()
```
  make a menu with the options
    0) exit
    1) manage checking account
    2) manage savings account
    3) change pin
  
  print "action (0-3): "
```

### void start()
```
  accept user input into an integer

  if 0 is entered
    exit the program
  else if 1 is entered
    print that the user has entered the Checking Account
    call the CheckingAccount main() method
  else if 2 is entered 
    print that the user has entered the Savings Account
    call the SavingsAccount main() menhod
  else if 3 is entered
    ??
    
```

## CheckingAccount{} // implements HasMenu
```
  double balance
  CheckingAccount()
  CheckingAccount(double balance)
  main()
  String menu()
  void start()
  double getBalance()
  String getBalanceString()
  void setBalance(double balance)
  void checkBalance()
  private double getDouble()
  void makeDeposit()
  void makeWithdrawal()
```

### CheckingAccount()
```
  this.balance = 0
```

### CheckingAccount(double balance)
```
  this.balance = incoming balance
```

### main()
```
  call the menu() method
  call the start() method
```

### String menu()
```
  print the CheckingAccount menu
    0) quit
    1) check balance
    2) make deposit
    3) make withdrawal

  print "enter 0-3: "
```

### void start()
```
  accept user input

  if 0 is entered
    quit the program
  if 1 is entered 
    call the checkBalance() method
  if 2 is entered
    call the makeDeposit() method
  if 3 is entered
    call the makeWithdrawal() method
  
```

### double getBalance()
```
  return the this.balance variable
```

### String getBalanceString()
```
  parse the this.balance variable to a string
  return that string
```

### void setBalance(double balance)
```
  set this.balance equal to the incoming balance
```

### checkBalance()
```
  print "balance" + this.balance variable
```

### private double getdouble()
```
  accept user input
  try to parse the user String input to double
  catch exeptions
```

### void makeDeposit()
```
  prompt user "How much to deposit? "
  accept user input

  this.balance += inputed balance
  
  call setBalance(double balance) pass the new balance
```

### void makeWithdrawal()
```
  prompt user "How much to withdraw? "
  accept user input

  this.balance -= inputed withdrawal amount

  call setBalance(double balance) pass the new balance
```

## SavingsAccount{} // extends CheckingAccount
```
  double interestRate
 
  main()
  calcInterest()
  void setInterestRate()
  double getInterestRate()

```

### main()
```
  call the menu() method
  call the start() method
```

### calcInterest()
```
```

### void setInterestRate()
```
```

### double getInterestRate()
```
```

## User{} // implements HasMenu, serializable
```
  String userName
  String PIN

  boolean login()
  boolean lgoin(userName, PIN)
  void serUserName(userName)
  String getUserName)
  void setPIN(PIN)
  String getPIN()
  abstract string getReport()
```

### boolean login()
```
  this.userName = "Bob";
  this.PIN = "1234";
```

### boolean login(userName, PIN)
```
  this.userName = incoming userName;
  this.PIN = incoming PIN
```

### String getUserName()
```
  return the UserName variable
```

### void setPIN(PIN)
```
  set the class PIN equal to the incoming PIN value
```

### String getPIN()
```
  return the PIN variable value
```

### String getReport() //abstract
```
```

## Customer{} // extends User class
```
  CheckingAccount checking
  SavingsAccount savings

  void main()
  Customer()
  Customer(userName, PIN)
  void start()
  String menu()
  void changePIN()
  String getReport()
```

### void main()
```
```

### customer()
```
```

### Customer(userName, PIN)
```
```

### void start()
```
```

### String menu()
```
```

### void changePin()
```
```

### String getReport()
```
```
