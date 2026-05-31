// 1. Вложенные классы с разными модификаторами
public class Outer {
    private class PrivateInner {}
    protected class ProtectedInner {}
    class PackageInner {}
    public class PublicInner {}

    void method() {
        PrivateInner p = new PrivateInner();
        ProtectedInner pr = new ProtectedInner();
        PackageInner pa = new PackageInner();
        PublicInner pu = new PublicInner();
    }
}

class OtherPackage {
    void test() {
        Outer o = new Outer();
        // Outer.PrivateInner p = o.new PrivateInner();
        // Outer.ProtectedInner pr = o.new ProtectedInner();
        // Outer.PackageInner pa = o.new PackageInner();
        Outer.PublicInner pu = o.new PublicInner();
    }
}

// 2. Inner class доступ к полям Outer
class Outer2 {
    private int a = 1;
    protected int b = 2;
    int c = 3;
    public int d = 4;

    class Inner {
        void method() {
            System.out.println(a);
            System.out.println(b);
            System.out.println(c);
            System.out.println(d);
        }
    }
}

// 3. Создание inner классов из внешнего класса
class Outer3 {
    private class InnerPrivate {
        int x = 10;
    }

    public class InnerPublic {
        int y = 20;
    }

    void method() {
        InnerPrivate p = new InnerPrivate();
        System.out.println(p.x);

        InnerPublic pu = new InnerPublic();
        System.out.println(pu.y);
    }
}

class External {
    void test() {
        Outer3 o = new Outer3();
        // Outer3.InnerPrivate p = o.new InnerPrivate();
        Outer3.InnerPublic pu = o.new InnerPublic();
    }
}