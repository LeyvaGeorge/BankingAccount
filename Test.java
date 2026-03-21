public class Test {
    public static void main(String[] args) {
        // Create a BankAccount object
        System.out.println("-- Testing BankAccount --");
        BankAccount John = new BankAccount();
        John.setFirstName("John");
        John.setLastName("Doe");
        John.deposit(1000.0);
        John.accountSummary();

        // Create a CheckingAccount object
        System.out.println("-- Testing CheckingAccount --");
        CheckingAccount Doe = new CheckingAccount();
        Doe.setFirstName("Jane");
        Doe.setLastName("Smith");
        Doe.deposit(500.0);
        Doe.displayAccount();

        // Test overdraft
        System.out.println("-- Testing Overdraft --");
        Doe.withdraw(600.0); // This will trigger the overdraft fee
        Doe.displayAccount();
    }
}
