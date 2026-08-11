import java.util.Scanner;

class Student {
    int id;
    String name;
    int[] marks = new int[5];
    int total;
    double average;
    char grade;

    // Accept student details
    public void acceptDetails(Scanner sc) {
        System.out.print("Enter Student ID: ");
        id = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Enter Student Name: ");
        name = sc.nextLine();

        System.out.println("Enter marks for 5 subjects:");
        for (int i = 0; i < 5; i++) {
            marks[i] = sc.nextInt();
        }
    }

    // Calculate total and average
    public void calculateTotalAndAverage() {
        total = 0;
        for (int m : marks) {
            total += m;
        }
        average = total / 5.0;
    }

    // Calculate grade
    public void calculateGrade() {
        if (average >= 90) grade = 'A';
        else if (average >= 75) grade = 'B';
        else if (average >= 60) grade = 'C';
        else if (average >= 40) grade = 'D';
        else grade = 'F';
    }

    // Display complete result
    public void displayResult() {
        System.out.println("\n--- Student Result ---");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Total Marks: " + total);
        System.out.println("Average: " + average);
        System.out.println("Grade: " + grade);
    }
}

public class StudentResultManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Create 5 student objects individually
        Student s1 = new Student();
        Student s2 = new Student();
        Student s3 = new Student();
        Student s4 = new Student();
        Student s5 = new Student();

        // Accept details
        System.out.println("Enter details for Student 1:");
        s1.acceptDetails(sc);
        System.out.println("Enter details for Student 2:");
        s2.acceptDetails(sc);
        System.out.println("Enter details for Student 3:");
        s3.acceptDetails(sc);
        System.out.println("Enter details for Student 4:");
        s4.acceptDetails(sc);
        System.out.println("Enter details for Student 5:");
        s5.acceptDetails(sc);

        // Calculate results
        s1.calculateTotalAndAverage(); s1.calculateGrade();
        s2.calculateTotalAndAverage(); s2.calculateGrade();
        s3.calculateTotalAndAverage(); s3.calculateGrade();
        s4.calculateTotalAndAverage(); s4.calculateGrade();
        s5.calculateTotalAndAverage(); s5.calculateGrade();

        // Display results
        s1.displayResult();
        s2.displayResult();
        s3.displayResult();
        s4.displayResult();
        s5.displayResult();

        // Find highest and lowest total
        Student highest = s1, lowest = s1;
        Student[] students = {s1, s2, s3, s4, s5};

        int sum = 0;
        for (Student s : students) {
            if (s.total > highest.total) highest = s;
            if (s.total < lowest.total) lowest = s;
            sum += s.total;
        }

        double classAverage = sum / 5.0;

        System.out.println("\n--- Summary ---");
        System.out.println("Highest Total: " + highest.name + " (" + highest.total + ")");
        System.out.println("Lowest Total: " + lowest.name + " (" + lowest.total + ")");
        System.out.println("Class Average: " + classAverage);

        sc.close();
    }
}
