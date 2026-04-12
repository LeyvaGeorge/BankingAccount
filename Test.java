public class Test {
    public static void main(String[] args) {
        // Create a CheckingAccount object and test its functionality
        CheckingAccount george = new CheckingAccount();
        george.setFirstName("George");
        george.setLastName("Leyva");
        george.deposit(125.75);
        george.displayAccount();
        // Test overdraft
        george.withdraw(450.00);
        george.displayAccount();
    }
}