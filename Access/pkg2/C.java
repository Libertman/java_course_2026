package pkg2;
import pkg1.A;

public class C {
    public void test() {
        A obj = new A();
        // System.out.println(obj.a); // Ошибка: private
        // System.out.println(obj.b); // Ошибка: package-private
        // System.out.println(obj.c); // Ошибка: protected
        System.out.println(obj.d);
    }

    public static void main(String[] args) {
        C c = new C();
        c.test();
    }
}