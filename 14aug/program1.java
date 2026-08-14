class MariammanBankAccount {
    static String bankName = "Mariamman Indian Bank";
    String accountHolder;
    String accountNumber;
    double balance;
    MariammanBankAccount(String accountHolder, String accountNumber, double balance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    void displayAccountDetails() {
        System.out.println("Bank Name: " + bankName);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance:" + balance);
    }
}
public class program1 {
    public static void main(String[] args) {
        MariammanBankAccount acc1 = new MariammanBankAccount("Sriram", "ACC1001", 5000);
        MariammanBankAccount acc2 = new MariammanBankAccount("Vignesh", "ACC1002", 12000);
        MariammanBankAccount acc3 = new MariammanBankAccount("Sudhir", "ACC1003", 7500);
        acc1.displayAccountDetails();
        acc2.displayAccountDetails();
        acc3.displayAccountDetails();
    }
}
