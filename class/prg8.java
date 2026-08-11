class Management {
    void managementInfo() {
        System.out.println("Management controls Schools, College and Placement.");
    }
}
class School extends Management {
    void teachers() {
        System.out.println("School Teachers");
    }
    void workers() {
        System.out.println("School Workers");
    }
    void students() {
        System.out.println("School Students");
    }
}
class College extends Management {
    void professors() {
        System.out.println("College Professors");
    }
    void transport() {
        System.out.println("College Transport Department");
    }
    void students() {
        System.out.println("College Students");
    }
}
class Placement extends Management {
    void staffs() {
        System.out.println("Placement Staffs");
    }
    void company() {
        System.out.println("Companies Visiting for Placement");
    }
    void training() {
        System.out.println("Placement Training");
    }
    void students() {
        System.out.println("Students Attending Placement");
    }
}
public class prg8 {
    public static void main(String[] args) {
        System.out.println(" SCHOOL ");
        School s = new School();
        s.managementInfo();
        s.teachers();
        s.workers();
        s.students();
        System.out.println("\n COLLEGE ");
        College c = new College();
        c.managementInfo();
        c.professors();
        c.transport();
        c.students();
        System.out.println("\n PLACEMENT ");
        Placement p = new Placement();
        p.managementInfo();
        p.staffs();
        p.company();
        p.training();
        p.students();
    }
}
