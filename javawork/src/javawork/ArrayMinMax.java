package javawork;

public class ArrayMinMax {

	public static void main(String[] args) {
		//Write a program to find the maximum and minimum values in an array of doubles.
		double[] numbers = {4.5, 2.3, 6.1, 1.0, 8.9};
		double max = numbers[0];
		double min = numbers[0];
		
		for (int i=1; i < numbers.length;i++) {
			if(numbers[i] > max);{
				max =numbers[i];
			}
			if (numbers[i] < min);{
				min = numbers[i];
			}
		}
		System.out.println("The max value of an array is:" + max);
		System.out.println("The min value of an array is:" + min);

	}

}
