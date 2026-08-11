class Employee {
    String employeeName;
    double employeeSalary;
    public Employee(String name, double salary) {
        this.employeeName = name;
        this.employeeSalary = salary;
    }
}
public class prg5 {
    public static void main(String[] args) {
        Employee emp1 = new Employee("John", 50000.0);
        Employee emp2 = new Employee("Jane", 60000.0);
        System.out.println(emp1.employeeName);
        System.out.println(emp2.employeeSalary);
    }
}
