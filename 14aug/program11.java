class BankAccount {
    String bankName;
    String accountNumber;
    String accountHolderName;
    String mobileNumber;
    String accountType;
    double balance;

    BankAccount(String bankName, String accountNumber, String accountHolderName, String mobileNumber, String accountType, double balance) {
        this.bankName = bankName;
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.mobileNumber = mobileNumber;
        this.accountType = accountType;
        this.balance = balance;
    }

    void displayAccountDetails() {
        System.out.println("       " + bankName);
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + accountHolderName);
        System.out.println("Mobile Number  : " + mobileNumber);
        System.out.println("Account Type   : " + accountType);
        System.out.println("Balance        : Rs." + balance);
    }
}
public class program11 {
    public static void main(String[] args) {
        BankAccount account1 = new BankAccount("MARIAMMAN INDIAN BANK", "1001", "Arun", "9876543210", "Savings", 25000);
        BankAccount account2 = new BankAccount("MARIAMMAN INDIAN BANK", "1002", "Kumar", "9876501234", "Current", 50000);
        account1.displayAccountDetails();
        account2.displayAccountDetails();
    }
}