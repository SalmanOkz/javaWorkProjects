package javawork;
import java.util.Scanner;
public class Helloworld {

	public static void main(String[] args) {
		String name;
		int age;
		char gendar;
		double height;
		
	Scanner input = new Scanner(System.in);
	System.out.println("Enter your name :");
	name = input.nextLine();
	System.out.println("Enter your Age :");
	age = input.nextInt();
	System.out.println("Enter your Height :");
	height = input.nextDouble();
	System.out.println("Enter your Gender :");
	gendar = input.next().charAt(0);
	
	System.out.println("Your Name:		 " + name);
	System.out.println("Your age:		 " + age);
	System.out.println("Your Height:	 " + height);
	System.out.println("Your Gender:	 " + gendar);
	}

}
