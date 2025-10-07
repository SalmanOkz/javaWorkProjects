package javawork;

class Student {
	private String Name;
	private double grade;
	public Student(String Name, double grade) {
		this.Name = "Name";
		this.grade = grade;
	}
	public String getLetterGrade() {
		if(grade >=90) {
			return "A";
		}else if(grade >=80) {
			 return "B";
        } else if (grade >= 70) {
            return "C";
        } else if (grade >= 60) {
            return "D";
        } else {
            return "F";
        }
		}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
/*Create a class called Student that has two private instance variables:
 *  name (a String) and grade (a double). Add a constructor 
 * that takes two parameters to initialize these instance variables.
 * Then, add a method to calculate the letter grade (A, B, C, D, or F) of 
 * a Student object based on their numeric grade (90-100 is an A, 80-89 is a B, and so on).*/
 