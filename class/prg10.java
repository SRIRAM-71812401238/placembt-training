class rent {
    void vehicle() {
        System.out.println("Vehicle Rent/n car /n bike /n bus");
    }

    void vehicle(String vehicleType) {
        System.out.println("Vehicle Rent: " + vehicleType);
    }

    void vehicle(int days) {
        System.out.println("Vehicle Rent for " + days + " days");
    }

    void vehicle(String num, int days) {
        System.out.println("Vehicle Rent for " + num + " for " + days + " days");
    }

    void vehicle(int amount, int days, String num) {
        System.out.println("Vehicle Rent for " + num + " for " + days + " days and amount is " + amount);
    }
}

public class prg10 {
    public static void main(String[] args) {
        rent r = new rent();
        r.vehicle();
    }
}
