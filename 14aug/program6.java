import java.util.*;
class setter{
    String MobileNum;
    String AccType;

    setter(String MobileNum, String AccType){
        this.MobileNum = MobileNum;
        this.AccType = AccType;
    }

    void setDetails() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Mobile Number: ");
        this.MobileNum = sc.nextLine();
        System.out.println("Enter Account Type: ");
        this.AccType = sc.nextLine();
    }
    void displayDetails() {
        System.out.println("Mobile Number: " + MobileNum);
        System.out.println("Account Type: " + AccType);
    }
    void setterdetails(String MobileNum, String AccType) {
        this.MobileNum = MobileNum;
    }
}
public class program6 {
    public static void main(String[] args) {
        setter s = new setter("", "");
        s.setDetails();
        s.setterdetails("1234567890", "Savings");
        s.displayDetails();
    }
}
