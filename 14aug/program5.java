import java.util.Scanner;

class getter {
    String Accname;
    String Acctype;
    int accNum;

    getter(String Accname, String Acctype, int accNum) {
        this.Accname = Accname;
        this.Acctype = Acctype;
        this.accNum = accNum;
    }

    void getDetails() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the accName:");
        this.Accname = sc.nextLine();
        System.out.println("enter the accType:");
        this.Acctype = sc.nextLine();
        System.out.println("enter the accNum:");
        this.accNum = sc.nextInt();
    }

    void displayDetails() {
        System.out.println("Account Name: " + Accname);
        System.out.println("Account Type: " + Acctype);
        System.out.println("Account Number: " + accNum);
    }
}

public class program5 {
    public static void main(String[] args) {
        getter g = new getter("", "", 0);
        g.getDetails();
        g.displayDetails();
    }
}
