public class BankAccount {
    // Fields
    String firstName;
    String lastName;
    int accountID;
    double balance;

    // Constructor
    BankAccount() {
        this.firstName = null;
        this.lastName = null;
        this.accountID = generateAccountID();
        this.balance = 0.0;
    }
    // Methods
    BankAccount(String firstName, String lastName,  double balance) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.accountID = generateAccountID();
        this.balance = balance;
    }

    //Generates a random account ID between 0 and 999999
    private int generateAccountID() {
        return (int)(Math.random() * 1000000);
    }

    //Methods that perform operations on the account
    void deposit(double amount) {
        this.balance += amount;
    }
    void withdraw(double amount) {
        this.balance -= amount;
    }
    double getBalance() {
        return this.balance;
    }

    // Getters and Setters
    void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    void setLastName(String lastName) {
        this.lastName = lastName;
    }
    void setAccountID(int accountID) {
        this.accountID = accountID;
    }
    String getFirstName() {
        return this.firstName;
    }
    String getLastName() {
        return this.lastName;
    }
    int getAccountID() {
        return this.accountID;
    }

    // Method to print account summary
    void accountSummary() {
        System.out.println("- Account Summary -");
        System.out.println("Name: " + this.firstName + " " + this.lastName);
        System.out.println("Account ID: " + this.accountID);
        System.out.println("Balance: $" + this.balance + "\n");
    }
}
