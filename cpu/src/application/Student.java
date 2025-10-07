package application;

public class Student{
private String name;
private String id;
private String email;
private String phone;
private int coursesEnrolled;

public Student(String name, String id, String email, String phone, int coursesEnrolled) {
    this.name = name;
    this.id = id;
    this.email = email;
    this.phone = phone;
    this.coursesEnrolled = coursesEnrolled;
}

@Override
public String toString() { 
	return "Name:" + name + " ID: "+ id + " Email: " + email + " Phone: " + phone +" Courses Enrolled: " + coursesEnrolled;
}
}