interface OuterInterface {
    void outerMethod();

    class NestedClass {
        public void nestedMethod() {
            System.out.println("Nested inside interface");
        }
    }
}

public class Nested {
    public static void main(String[] args) {
        OuterInterface.NestedClass obj = new OuterInterface.NestedClass();
        obj.nestedMethod();
    }
}