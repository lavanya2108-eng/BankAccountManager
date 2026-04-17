================================================================
       Bank Account Manager v1.0
       Lavanya Arora | SAP ID: 590016996
================================================================

PREREQUISITES
  - JDK 17 or higher
  - Apache Maven 3.8+

HOW TO COMPILE & RUN THE APPLICATION
  1. Open a terminal in the project root directory.
  2. Compile:   mvn clean compile
  3. Run:       mvn exec:java -Dexec.mainClass="com.bank.app.BankApp"
     OR:        mvn package && java -jar target/bank-account-manager-1.0-SNAPSHOT.jar

HOW TO RUN TESTS
  mvn test

PROJECT STRUCTURE
  src/main/java/com/bank/app/
    ├── Accountable.java          (Interface)
    ├── Account.java              (Abstract base class)
    ├── SavingsAccount.java       (Inheritance from Account)
    ├── BankService.java          (Composition - manages accounts)
    ├── InsufficientFundsException.java  (Custom exception)
    └── BankApp.java              (Swing UI - main entry point)

  src/test/java/com/bank/app/
    └── BankServiceTest.java      (16 JUnit 5 test cases)

OOP CONCEPTS USED
  - Encapsulation (private fields, getters/setters)
  - Inheritance (SavingsAccount extends Account)
  - Abstraction (Accountable interface, abstract Account class)
  - Composition (BankService HAS-A collection of Accounts)

FEATURES
  1. Create Account
  2. Deposit Money
  3. Withdraw Money
  4. Transfer Money
  5. View Balance / Statement

================================================================
