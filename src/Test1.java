public class Test1 {
    public static void main(String[] args) {

        Account1 a1 = new Account1(100);
        Account1 a2 = new Account1();

        a1.display();
        a2.display();

        a2.setBalance(2000);

        a1.display();
        a2.display();

        a1.deposit(500);

        a1.display();
        a2.display();

        a2.withdraw(200);

        a1.display();
        a2.display();

        Account1.setCount(20);

        Account1 a3 = new Account1();
        Account1 a4 = new Account1(700);

        a1.display();
        a2.display();
        a3.display();
        a4.display();

    }
}
