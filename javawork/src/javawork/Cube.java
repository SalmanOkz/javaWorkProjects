package javawork;

public class Cube {

	
	    public static void main(String[] args) {
	        // create object using default constructor
	        Calculator calc1 = new Calculator();

	        // create object using parameterized constructor
	        Calculator calc2 = new Calculator("Hello, World!");

	        // call methods via objects
	        System.out.println("Square of 5: " + calc1.calculateSquare(5));
	        System.out.println("Cube of 5: " + calc1.calculateCube(5));
	        System.out.println("Factorial of 5: " + calc1.calculateFactorial(5));
	        System.out.println("Multiplication table of 5:");
	        calc1.generateTable(5);

	        System.out.println("Square of 3: " + calc2.calculateSquare(3));
	        System.out.println("Cube of 3: " + calc2.calculateCube(3));
	        System.out.println("Factorial of 3: " + calc2.calculateFactorial(3));
	        System.out.println("Multiplication table of 3:");
	        calc2.generateTable(3);
	    }
	}

