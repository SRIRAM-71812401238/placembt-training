class Customer{
    int accNum;
    String AccholderName;
    int mobileNum;
    String AccType;
    double balance;

    Customer(int accNum, String AccholderName, int mobileNum, String AccType, double balance){
        this.accNum = accNum;
        this.AccholderName = AccholderName;
        this.mobileNum = mobileNum;
        this.AccType = AccType;
        this.balance = balance;
    }
    void displayAccountDetails() {
        System.out.println("Account Number: " + accNum);
        System.out.println("Account Holder Name: " + AccholderName);
        System.out.println("Mobile Number: " + mobileNum);
        System.out.println("Account Type: " + AccType);
        System.out.println("Balance: " + balance);
    }
}
public class program2 {
    public static void main(String[] args) {
        Customer c1 = new Customer(1001, "Sriram", 1234567890, "Savings", 5000);
        Customer c2 = new Customer(1002, "Vignesh", 987654321, "Current", 12000);
        Customer c3 = new Customer(1003, "Sudhir", 1122334455, "Savings", 7500);
        c1.displayAccountDetails();
        c2.displayAccountDetails();
        c3.displayAccountDetails();
    }
}
