import java.util.Scanner;
public class prg2{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int num= sc.nextInt();
        if(num==2){
            System.out.println("prime");
        }
        while(num>2){
            if(num%2==0){
                System.out.println("not prime");
                break;
            }
            else{
                System.out.println("prime");
                break;
            }

        }
    }    
}
