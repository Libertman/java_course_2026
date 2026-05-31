public class Animal {
    public static void main(String[] args) {
        class Animal {}
        class Dog extends Animal {}

        Dog dog = new Dog();
        boolean r4i = dog instanceof Animal;
        boolean r5i = dog instanceof Dog;

        String sNull = null;
        boolean r6i = sNull instanceof String;
    }
}