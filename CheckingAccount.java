public class CheckingAccount extends BankAccount {
    double interestRate = 0.15 ; // 15% interest rate
    double overDraaftFee = 30.0; // $30 overdraft fee

    void processWithdrawal() {
        System.out.println("Adding overdraft fee of $" + this.overDraaftFee);
        super.withdraw(this.overDraaftFee);
    }
    
    void withdraw(double amount) {
        if (amount > this.balance) {
            System.out.println("Insufficient funds. Processing overdraft...");
            processWithdrawal();
        }
        super.withdraw(amount);
    }

    void displayAccount(){
        this.accountSummary();
        System.out.println("Interest Rate: " + this.interestRate + "\n");
    }
}
