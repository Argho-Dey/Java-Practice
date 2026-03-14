import java.lang.*;
public class Student
{
    private int id;
    private double cgpa;
    public Student()
    {System.out.println("Empty Cons");}
    public Student (int id, double cgpa)
    {
        System.out.println("parmiterized cons");
        setId(id);
        setCgpa(cgpa);
    }
    public void setId (int id)
    {
        this.id = id;
    }
    public void setCgpa (double cgpa)
    {
        if (cgpa>=0 && cgpa<=4)
        {
            this.cgpa=cgpa;
        }
        else
        {System.out.println("Invalid");}
    }
    public int getId()
    {return id;}
    public double getCgpa()
    {return cgpa;}
    public void display()
    {
        System.out.println("ID:"+id);
        System.out.println("Cgpa:"+cgpa);

    }
    public static void main(String[]args)
    {Student S1=new Student ();
        S1.setId(101);
        S1.setCgpa(3.4);
        S1.display();
        Student S2=new Student(102,3.7);
        S2.display();
    }

}