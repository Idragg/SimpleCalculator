package calculator.model;

public class Calculator {

    public Calculator() {

    }

    public int add(int a, int b) {
        return a + b;
    }

    public int sub(int a, int b) {
        return a - b;
    }

    public double div(double a, double b) {
        try {
            return a / b;
        }catch (ArithmeticException e) {
            return 0.0;
        }
    }

    public double multi(double a, double b) {
        return a * b;
    }
}
