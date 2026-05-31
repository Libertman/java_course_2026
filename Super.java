// 1. super keyword demo
class A {
    int x = 10;

    A(int value) {
        System.out.println("Constructor A, value: " + value);
    }

    void print() {
        System.out.println("A");
    }
}

class B extends A {
    int x = 20;

    B() {
        super(100);
    }

    void print() {
        System.out.println("x from super: " + super.x);
        System.out.println("x from this: " + this.x);
        super.print();
    }
}

// 2. Constructor chaining with this()
class C {
    int a, b, c, z;

    public C() {
        this(0, 0, 0);
    }

    public C(int a) {
        this(a, 0, 0);
    }

    public C(int a, int b) {
        this(a, b, 0);
    }

    public C(int a, int b, int c) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.z = 1;
    }

    public void display() {
        System.out.println("a=" + a + ", b=" + b + ", c=" + c + ", z=" + z);
    }
}

public class Super {
    public static void main(String[] args) {
        // Demo 1
        B objB = new B();
        objB.print();

        // Demo 2
        C obj1 = new C();
        C obj2 = new C(5);
        C obj3 = new C(1, 2);
        C obj4 = new C(1, 2, 3);

        System.out.println("\nConstructor chaining demo:");
        System.out.print("new C(): "); obj1.display();
        System.out.print("new C(5): "); obj2.display();
        System.out.print("new C(1, 2): "); obj3.display();
        System.out.print("new C(1, 2, 3): "); obj4.display();
    }
}