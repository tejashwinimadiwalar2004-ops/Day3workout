class Calculator {

    // Method 1
    int add(int a, int b) {
        return a + b;
    }

    // Method 2
    double add(double a, double b) {
        return a + b;
    }

    // Method 3
    int add(int a, int b, int c) {
        return a + b + c;
    }
}

// Main Class
class CalculatorMain {
    public static void main(String[] args) {

        Calculator calc = new Calculator();

        System.out.println("Sum (int, int): " + calc.add(5, 10));
        System.out.println("Sum (double, double): " + calc.add(5.5, 4.5));
        System.out.println("Sum (int, int, int): " + calc.add(2, 3, 4));
    }
}
