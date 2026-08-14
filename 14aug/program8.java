import java.util.Scanner;
class bankdeposit{
    double balance;
    double amount;

    bankdeposit(double balance, double amount){
        this.balance = balance;
        this.amount = amount;
    }
    void deposit(){
        balance += amount;
        System.out.println("Amount deposited: " + amount);
        System.out.println("New balance: " + balance);
    }
}
public class program8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter initial balance: ");
        double balance = scanner.nextDouble();
        System.out.print("Enter amount to deposit: ");
        double amount = scanner.nextDouble();
        bankdeposit bd = new bankdeposit(balance, amount);
        bd.deposit();
    }

}