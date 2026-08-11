import java.util.*;

public class prg6 {

    public static class Student {
        Mark mark = new Mark();
    }

    public static class Mark {
        Staff staff = new Staff();
    }
    public static class Staff {
        int id;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student s = new Student();
        System.out.print("Enter Staff ID: ");
        s.mark.staff.id = sc.nextInt();
        System.out.println("Staff ID stored: " + s.mark.staff.id);

        sc.close();
    }
}
