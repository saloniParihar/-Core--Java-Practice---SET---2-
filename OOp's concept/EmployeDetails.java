import java.util.Scanner;
public class EmployeDetails{
    public String name;
    public String Deparment;
    public double salary;

    //Constructor

    public EmployeDetails(String n, String d, double s)
    {
        this.name = n;
        this.Deparment = d;
        this.salary = s;
    }

    //function to display details

     public void display()
    {
        System.out.println("----Details Of the Employe -----");
        System.out.println("Name of the Employe = "+name);
        System.out.println("Department of the Employe = "+Deparment);
        System.out.println("Salary = "+salary);
    }

    public static void main(String args[])
    {
        EmployeDetails obj = new EmployeDetails("Saloni","Java Developer",10.0);
        obj.display();

    }
}