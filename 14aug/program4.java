import java.util.Scanner;
class constructors{
    String accNum;
    String accHolderName;
    int mobileNum;
    String accType;
    double balance;

    constructors(String accNum, String accHolderName, int mobileNum, String accType, double balance){
        this.accNum = accNum;
        this.accHolderName = accHolderName;
        this.mobileNum = mobileNum;
        this.accType = accType;
        this.balance = balance;
    }
    void displayAccountDetails() {
        System.out.println("Account Number: " + accNum);
        System.out.println("Account Holder Name: " + accHolderName);
        System.out.println("Mobile Number: " + mobileNum);
        System.out.println("Account Type: " + accType);
        System.out.println("Balance: " + balance);
    }
}
public class program4 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter Account Number: ");
        String accNum = sc.nextLine();
        System.out.println("Enter Account Holder Name: ");
        String accHolderName = sc.nextLine();
        System.out.println("Enter Mobile Number: ");
        int mobileNum = sc.nextInt();
        sc.nextLine(); 
        System.out.println("Enter Account Type: ");
        String accType = sc.nextLine();
        System.out.println("Enter Balance: ");
        double balance = sc.nextDouble();
        constructors c = new constructors(accNum, accHolderName, mobileNum, accType, balance);
        c.displayAccountDetails();
    }
}