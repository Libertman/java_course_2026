public class Calculator {

    /**
     * Складывает два числа.
     * @param a первое слагаемое
     * @param b второе слагаемое
     * @return сумма a и b
     */
    public int sum(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();

        int result = calc.sum(5, 3);
        System.out.println("Сумма: " + result);

        System.out.println("10 + 20 = " + calc.sum(10, 20));
        System.out.println("-5 + 7 = " + calc.sum(-5, 7));
    }
}