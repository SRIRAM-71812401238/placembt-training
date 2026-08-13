class Bankacc {
    void deposit(double amt) {
        System.out.println("Deposit: " + amt);
    }

    void deposit(double amt, String description) {
        System.out.println("Deposit: " + amt + " Description: " + description);
    }

    void deposit(double amt, String description, int id) {
        System.out.println("Deposit: " + amt + " Description: " + description + " ID: " + id);
    }
}

class savings extends Bankacc {
    void interest_calculation(double amt) {
        System.out.println("Interest Calculation: " + amt * 0.06);
    }
}

class current extends Bankacc {
    void interest_calculation(double amt) {
        System.out.println("Interest Calculation: " + amt * 0.02);
    }
}

public class prg9 {
    public static void main(String[] args) {
        Bankacc bankacc = new Bankacc();
        bankacc.deposit(1000);
        bankacc.deposit(2000, "Salary");
        bankacc.deposit(3000, "Bonus", 12345);

        savings savingsAcc = new savings();
        savingsAcc.interest_calculation(5000);

        current currentAcc = new current();
        currentAcc.interest_calculation(8000);
    }
}