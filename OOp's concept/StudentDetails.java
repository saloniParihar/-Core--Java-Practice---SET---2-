import java.util.Scanner;

public class StudentDetails {
    public String name;
    public int rollNo;
    public float marks;

    void displayDetails() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the name of the Student = ");
        name = sc.next();
        System.out.print("Enter the Roll no of the Studetn = ");
        rollNo = sc.nextInt();
        System.out.println("Enter the marks of the Student = ");
        marks = sc.nextInt();

        System.out.println("----Details Of The Student----");
        System.out.println("Name = " + name);
        System.out.println("RollNo = " + rollNo);
        System.out.println("Marks = " + marks);
    }

    public static void main(String args[]) {
        StudentDetails obj = new StudentDetails();
        obj.displayDetails();
    }
}
