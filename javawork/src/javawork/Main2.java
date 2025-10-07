package javawork;

/*Create a class called Person that has two private instance
variables: name (a String) and age (an int).
Add a constructor that takes two parameters to initialize these instance variables.
Then, add two getter methods to retrieve the name and age of a Person object.
*/

public class Main2 {
	String name;
	int age;
	public Main2(String name , int age) {
		 this.name = "Muhammad";
		 this.age = age;
	}
	public String getName(String name) {
		return name;
	}
	public int getAge(int age) {
		return age;
	}
	public static void main(String[] args) {
		Main2 mi = new Main2( "Muhammad",  30);
		
		System.out.println(mi.name + "" + mi.age);

	}

}
