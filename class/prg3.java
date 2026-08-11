import java.util.Scanner;

public class prg3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        int odd = 0, even = 0;
        int placeOdd = 1, placeEven = 1;

        while (num > 0) {
            int digit = num % 10;

            if (digit % 2 == 0) {
                even = digit * placeEven + even;
                placeEven *= 10;
            } else {
                
                odd = digit * placeOdd + odd;
                placeOdd *= 10;
            }

            num /= 10;
        }

        System.out.println("odd=" + odd);
        System.out.println("even=" + even);
        System.out.println("diff=" + (odd - even));

        sc.close();
    }
}
