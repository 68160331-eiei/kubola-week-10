public class Circle1 {
    int radius;

    Circle1() {
        radius = 1;
    }

    Circle1(int r) {
        radius = r;
    }

    double area() {
        return 3.1416 * radius * radius;
    }

    double circumference() {
        return 2 * 3.1416 * radius;
    }

    void display() {
        System.out.println("Circle : \n" + "Radius : " + radius);
        System.out.printf("Area = %.2f\n", area());
        System.out.printf("Circumference = %.2f\n", circumference());
    }
}