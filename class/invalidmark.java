import java.util.Scanner;
class InvalidMarkException extends Exception {
    public InvalidMarkException(String message) {
        super("Error: " + message);
    }
}
class ValidMark {
    public static void checkMarks(int[] marks) throws InvalidMarkException {
        int sum = 0;
        for (int arr : marks) {
            if (arr < 0 || arr > 100) {
                throw new InvalidMarkException("Invalid mark: " + arr);
            }
            sum += arr;
        }
        int average = sum / marks.length;
        System.out.println("Average marks: " + average);
    }
}
public class invalidmark {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] marks = new int[5];
        System.out.println("Enter marks of 5 subjects:");
        for (int i = 0; i < 5; i++) {
            marks[i] = sc.nextInt();
        }
        try {
            ValidMark.checkMarks(marks);
        } catch (InvalidMarkException e) {
            System.out.println(e.getMessage());
        }
    }
}
