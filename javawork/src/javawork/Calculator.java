package javawork;

public class Calculator {
    private int square = 2;
    private int cube = 3;

    public Calculator() {
        System.out.println("Inside Default Constructor");
    }

    public Calculator(String message) {
        System.out.println("Inside Parameterized Constructor: " + message);
    }

    public int calculateSquare(int x) {
        return x * x;
    }

    public int calculateCube(int x) {
        return x * x * x;
    }

    public int calculateFactorial(int x) {
        if (x == 0) {
            return 1;
        } else {
            return x * calculateFactorial(x - 1);
        }
    }

    public void generateTable(int x) {
        for (int i = 1; i <= 10; i++) {
            System.out.printf("%d x %d = %d\n", x, i, x * i);
        }
    }
}
