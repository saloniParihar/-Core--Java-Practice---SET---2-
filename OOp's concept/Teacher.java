//Single Inheritance
 class Employe
 {
    String name; 
    int EmpId;
     public void show()
     {
        System.out.println("Name = "+name);
        System.out.println("Employe ID = "+EmpId);
    }
}
public class Teacher extends Employe
{
    String Department;
    void accept()
        {
            System.out.println("This the Teacher class");
            System.out.println("Department = "+Department);
        }
    public static void main(String args[])
    {
        Teacher obj = new Teacher();
        obj.name = "Saloni";
        obj.EmpId = 101;
        obj.Department = "Computer Science";
        obj.accept();
        obj.show();
    }
}
