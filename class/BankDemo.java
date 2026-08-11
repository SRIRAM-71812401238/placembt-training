// Abstract base class
abstract class Bank {
    String bankName;

    Bank(String bankName) {
        this.bankName = bankName;
    }
    abstract double getRateOfInterest();
    void showBankName() {
        System.out.println("Bank: " + bankName);
    }
}

class SBI extends Bank {
    SBI() {
        super("SBI Bank");
    }

    @Override
    double getRateOfInterest() {
        return 6.5;
    }
}
class HDFC extends Bank {
    HDFC() {
        super("HDFC Bank");
    }

    @Override
    double getRateOfInterest() {
        return 7.2;
    }
}
public class BankDemo {
    public static void main(String[] args) {
        Bank b1 = new SBI();
        Bank b2 = new HDFC();

        b1.showBankName();
        System.out.println("Rate of Interest: " + b1.getRateOfInterest() + "%");

        b2.showBankName();
        System.out.println("Rate of Interest: " + b2.getRateOfInterest() + "%");
    }
}
