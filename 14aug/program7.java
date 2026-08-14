import java.util.*;
class setter {
    String Accname;
    String MobileNum;
    String AccType;
    double Balance;
    setter(String MobileNum, String AccType, double Balance, String Accname) {
        this.MobileNum = MobileNum;
        this.AccType = AccType;
        this.Balance = Balance;
        this.Accname = Accname;
    }
    void setDetails() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Mobile Number: ");
        this.MobileNum = sc.nextLine();
        System.out.println("Enter Account Type: ");
        this.AccType = sc.nextLine();
        System.out.println("Enter Balance: ");
        this.Balance = sc.nextDouble();
    }
    void displayDetails() {
        System.out.println("Mobile Number: " + MobileNum);
        System.out.println("Account Type: " + AccType);
        System.out.println("Account Name: " + Accname);
        System.out.println("Balance: " + Balance);
    }
    void setterdetails(String Accname) {
        this.Accname = Accname;
    }
}
public class program7 {
    public static void main(String[] args) {
        setter s = new setter("1234567890", "Savings", 1000.0, "John Doe");
        s.setDetails();
        s.setterdetails("Jane Doe");
        s.displayDetails();
    }
}
