public class Calculator {

    public int sum(int a, int b) {
        return a + b;
    }

    public int sum(int... numbers) {
        int total = 0;
        for (int n : numbers) {
            total += n;
        }
        return total;
    }

    public double sum(double... numbers) {
        double total = 0;
        for (double n : numbers) {
            total += n;
        }
        return total;
    }
}

public class Parameters {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        calc.sum(2, 3);
        calc.sum(1, 2, 3, 4, 5);
        calc.sum(1.5, 2.5);
    }
}