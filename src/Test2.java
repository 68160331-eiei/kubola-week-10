public class Test2 {
    public static void main(String[] args) {
        Triangle1 t1;
        Rectangle1 r1;
        Circle1 c1,c2;
        r1 = new Rectangle1(3,6);
        t1 = new Triangle1(2,5);
        c1 = new Circle1(7);
        c2 = new Circle1();
        t1.display();
        r1.display();
        c1.display();
    }
}

