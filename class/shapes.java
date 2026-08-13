class Shapes {

    void area() {
        System.out.println("Area of Shapes");
    }

    void area(int side) {
        System.out.println("Area of Square = " + (side * side));
    }

    void area(int length, int breadth) {
        System.out.println("Area of Rectangle = " + (length * breadth));
    }

    void area(int breath, double height) {
        System.out.println("Area of Triangle= " + (0.5 * (height * breath)));
    }

    void area(double radius) {
        System.out.println("Area of Circle = " + (3.14 * radius * radius));
    }

    public static void main(String[] args) {
        Shapes sh = new Shapes();
        sh.area();
        sh.area(5);
        sh.area(4, 6);
        sh.area(3, 5.0);
        sh.area(2.5);
    }

}