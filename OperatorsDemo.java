public class OperatorsDemo {
    public static void main(String[] args) {
        // Арифметические операторы
        int a = 10 + 5;
        int b = 10 - 5;
        int c = 10 * 5;
        int d = 10 / 3;
        double e = 10.0 / 3;
        int f = 10 % 3;
        String s = "Hello" + " " + "World";
        String s2 = "Value: " + 42;

        // Составные операторы
        int x = 5;
        x += 3;
        x -= 2;
        x *= 2;
        x /= 3;
        x %= 3;

        // Инкремент/декремент
        int i = 5;
        int a1 = ++i;
        int b1 = i++;
        int j = 5;
        int c1 = --j;
        int d1 = j--;

        // Операторы сравнения
        int a2 = 5, b2 = 10;
        boolean r1 = a2 == b2;
        boolean r2 = a2 != b2;
        boolean r3 = a2 > b2;
        boolean r4 = a2 >= b2;
        boolean r5 = a2 < b2;
        boolean r6 = a2 <= b2;

        // Побитовые операторы
        int a3 = 5, b3 = 3;
        int r1b = a3 & b3;
        int r2b = a3 | b3;
        int r3b = a3 ^ b3;
        int r4b = ~a3;
        int x2 = 8;
        int s1 = x2 >> 1;
        int s2 = x2 >>> 1;
        int s3 = x2 << 1;

        // Логические операторы
        boolean a4 = true, b4 = false;
        boolean r1l = a4 && b4;
        boolean r2l = a4 || b4;
        boolean r3l = a4 & b4;
        boolean r4l = a4 | b4;
        boolean r5l = !a4;

        // Тернарный оператор
        int age = 18;
        String status = (age >= 18) ? "Взрослый" : "Ребенок";

        // Приоритет операторов
        int result = (2 + 3) * 4;

        // Оператор instanceof
        int[] arr = new int[5];
        arr[0] = 10;

        String str = "Hello";
        boolean r1i = str instanceof String;
        boolean r2i = str instanceof Object;

        Integer num = 42;
        boolean r3i = num instanceof Number;
    }
}