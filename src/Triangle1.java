public class Triangle1 {
    int base;
    int height;
    Triangle1() {
        base = 1;
        height = 1;
    }
    Triangle1(int b, int h) {
        base = b;
        height = h;
    }
    double area() {
        return 1.0 / 2 * base * height;
    }
    void display() {
        System.out.println("Triangle: ");
        System.out.println("Base: " + base + " Height: " + height);
        System.out.println("Area =  " + area());
    }
}

