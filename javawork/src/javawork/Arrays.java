package javawork;

public class Arrays {

	public static void main(String[] args) {
		int [] numbers = {2,3,4,5,6,66,77,66};
		int sum = 0;
		for(int i=0;i<numbers.length; i++) {
			sum += numbers[i];
			
		}
		System.out.println("sum of all elements in an arry:" + sum);

	}

}
/*Write a program to find the sum of all elements in an array of integers.*/