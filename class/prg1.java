import java.util.Scanner;

public class prg1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int day = sc.nextInt();
        int month = sc.nextInt();
        int year = sc.nextInt();
        if (year >= 1000 && year <= 9999) {
            if (month >= 1 && month <= 12) {
                if (month == 1 || month == 3 || month == 5 || month == 7 ||
                    month == 8 || month == 10 || month == 12) {
                    if (day >= 1 && day <= 31) {
                        System.out.println("Valid Date");
                    } else {
                        System.out.println("Invalid Date");
                    }
                }
                else if (month == 4 || month == 6 || month == 9 || month == 11) {
                    if (day >= 1 && day <= 30) {
                        System.out.println("Valid Date");
                    } else {
                        System.out.println("Invalid Date");
                    }
                }
                if(month == 2) {
                    if (year % 4 == 0) {
                        if (day >= 1 && day <= 29) {
                            System.out.println("Valid Date");
                        } else {
                            System.out.println("Invalid Date");
                        }
                    } else {
                        if (day >= 1 && day <= 28) {
                            System.out.println("Valid Date");
                        } else {
                            System.out.println("Invalid Date");
                        }
                    }
                }
            } else {
                System.out.println("Invalid Date");
            }
        } else {
            System.out.println("Invalid year");
        }
    }
}
