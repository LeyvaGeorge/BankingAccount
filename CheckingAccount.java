public class CheckingAccount extends BankAccount {
    double interestRate = 0.15 ; // 15% interest rate
    double overDraftFee = 30.0; // $30 overdraft fee

    //Constructor
    public CheckingAccount() {
        super();
    }
    
    public CheckingAccount(String firstName, String lastName, double balance) {
        super(firstName, lastName, balance);
    }

    
    void processWithdrawal(double amount) {
        if (amount > this.balance) {
            System.out.println("Insufficient funds. Processing overdraft...");
            System.out.println("Adding overdraft fee of $" + this.overDraftFee);
            amount += this.overDraftFee; // Add overdraft fee to the withdrawal amount
            super.withdraw(this.overDraftFee);
        } else {
            super.withdraw(amount);
        }        
    }
    

    void displayAccount(){
        this.accountSummary();
        System.out.println("Interest Rate: " + this.interestRate + "\n");
    }
}
