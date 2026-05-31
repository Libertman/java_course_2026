package pkg1;

public class B {
    public void test() {
        A obj = new A();
        // System.out.println(obj.a); // Ошибка: private
        System.out.println(obj.b);
        System.out.println(obj.c);
        System.out.println(obj.d);
    }

    public static void main(String[] args) {
        B b = new B();
        b.test();
    }
}