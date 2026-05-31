// Overloading
class MathUtils {
    public int sum(int a, int b) {
        return a + b;
    }

    public int sum(int a, int b, int c) {
        return a + b + c;
    }

    public double sum(double a, double b) {
        return a + b;
    }
}

// Overriding
class Animal {
    public void sound() {
        System.out.println("Животное издает звук");
    }
}

class Dog extends Animal {
    @Override
    public void sound() {
        System.out.println("Собака лает");
    }
}

public class Methods {
    public static void main(String[] args) {
        // Overloading demo
        MathUtils math = new MathUtils();
        System.out.println("sum(5, 3) = " + math.sum(5, 3));
        System.out.println("sum(5, 3, 2) = " + math.sum(5, 3, 2));
        System.out.println("sum(5.5, 3.3) = " + math.sum(5.5, 3.3));

        // Overriding demo
        Animal a = new Dog();
        a.sound();
    }
}