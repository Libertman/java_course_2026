// Enum 1: Color
enum Color {
    RED("#FF0000"),
    GREEN("#00FF00"),
    BLUE("#0000FF");

    private String hexCode;

    Color(String hexCode) {
        this.hexCode = hexCode;
    }

    public String getHexCode() {
        return hexCode;
    }
}

// Enum 2: Operation
enum Operation {
    PLUS("+") {
        double apply(double a, double b) { return a + b; }
    },
    MINUS("-") {
        double apply(double a, double b) { return a - b; }
    };

    private String symbol;

    Operation(String symbol) {
        this.symbol = symbol;
    }

    abstract double apply(double a, double b);

    public String getSymbol() {
        return symbol;
    }
}

public class Enum {
    public static void main(String[] args) {
        // Color demo
        Color red = Color.RED;
        System.out.println("Color: " + red + ", Hex: " + red.getHexCode());

        for (Color color : Color.values()) {
            System.out.println(color + " -> " + color.getHexCode());
        }

        // Operation demo
        Operation plus = Operation.PLUS;
        Operation minus = Operation.MINUS;

        double a = 10, b = 5;
        System.out.println(a + " " + plus.getSymbol() + " " + b + " = " + plus.apply(a, b));
        System.out.println(a + " " + minus.getSymbol() + " " + b + " = " + minus.apply(a, b));
    }
}