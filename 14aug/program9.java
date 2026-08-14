import java.util.Scanner;
class bankwithdraw{
    double balance;
    double amount;

    bankwithdraw(double balance, double amount){
        this.balance = balance;
        this.amount = amount;
    }
    void withdraw(){
        if(amount <= 0){
            System.out.println("Invalid withdrawal amount.");
        } else if(amount > balance){
            System.out.println("Insufficient balance.");
        } else {
            balance -= amount;
            System.out.println("Amount withdrawn: " + amount);
            System.out.println("New balance: " + balance);
        }
    }
}
public class program9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter initial balance: ");
        double balance = scanner.nextDouble();
        System.out.print("Enter amount to withdraw: ");
        double amount = scanner.nextDouble();
        bankwithdraw bw = new bankwithdraw(balance, amount);
        bw.withdraw();
    }
}