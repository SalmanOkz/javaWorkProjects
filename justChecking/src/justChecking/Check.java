package justChecking;
import java.util.Scanner;

public class Check {

    private String name;
    private String clgName;
    private String mobileNo;
    private int Age;
    private int id;

    public Check(String name, String clgName, String mobileNo, int Age, int id) {
        this.name = name;
        this.clgName = clgName;
        this.mobileNo = mobileNo;
        this.Age = Age;
        this.id = id;
    }

    public static String getName() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your Name: ");
        return scanner.nextLine();
    }

    public static String getClgName() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your College Name: ");
        return scanner.nextLine();
    }

    public static int getAge() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your Age: ");
        return scanner.nextInt();
    }

    public static void main(String[] args) {
        String name = getName();
        String clgName = getClgName();
        int age = getAge();

        // Instantiate the object with user inputs
        Check check = new Check(name, clgName, "", age, 0);
        System.out.println("Your name is:  " + name + "  your are in:   "+clgName+"  college"+" you "+age+" year old");
    }
}
