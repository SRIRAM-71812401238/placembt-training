class Accdetails{
    private int AccNum;
    private String AccHolderName;
    private int MobileNum;
    private String AccType;
    private double Balance;

    Accdetails(int AccNum, String AccHolderName, int MobileNum, String AccType, double Balance){
        this.AccNum = AccNum;
        this.AccHolderName = AccHolderName;
        this.MobileNum = MobileNum;
        this.AccType = AccType;
        this.Balance = Balance;
    }

    void getAccDetails() {
        
        System.out.println("Account Number: " + AccNum);
        System.out.println("Account Holder Name: " + AccHolderName);
        System.out.println("Mobile Number: " + MobileNum);
        System.out.println("Account Type: " + AccType);
        System.out.println("Balance: " + Balance);

    }
}
public class program3 {
    public static void main(String[] args) {
        Accdetails c1 = new Accdetails(1001, "Sriram", 1234567890, "Savings", 5000);
        Accdetails c2 = new Accdetails(1002, "Vignesh", 987654321, "Current", 12000);
        Accdetails c3 = new Accdetails(1003, "Sudhir", 1122334455, "Savings", 7500);
        c1.getAccDetails();
        c2.getAccDetails();
        c3.getAccDetails();

    }
}