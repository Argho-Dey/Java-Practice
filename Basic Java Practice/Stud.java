import java.lang.*;
public class Stud
{
	private int id;
	private String name;
	private double cgpa;
	private int creditcom;
	public Stud()
	{
		System.out.println("Empty cons");
	}
	public Stud (int id, String name, double cgpa, int creditcom)
	{
		System.out.println("Parmiter cons");
		setid(id);
		setname(name);
		setcgpa(cgpa);
		setcreditcom(creditcom);
	}
	public void setid(int id)
	{
		this.id =id;
	}
	public void setname(String name)
	{
		this.name=name;
	}
	public void setcgpa (double cgpa)
    {
        if (cgpa>=0 && cgpa<=4)
        {
            this.cgpa=cgpa;
        }
        else
        {System.out.println("Invalid");}
    }
	public void setcreditcom(int creditcom)
	{
		this.creditcom=creditcom;
	}
	public int getid()
	{
		return id;
	}
	public String getname()
	{
		return name;
	}
	public double getcgpa()
	{
		return cgpa;
	}
	public int getcreditcom()
	{
		return creditcom;
	}
	public void scholarship()
	{
		if (cgpa>=3.75)
		{System.out.println("Congraculation! You will Get 20% Scholarship");}
	else
		{System.out.println("Sorry! You are not elligable for Scholarship!");}
	}
	public void display()
	{
		System.out.println("Id: "+id);
		System.out.println("Name: "+name);
		System.out.println("Cgpa: "+cgpa);
		System.out.println("Credit complete: "+creditcom);
	}
	public static void main(String[]args)
	{
		Stud S1=new Stud();
		S1.setid(2345);
		S1.setcgpa(3.3);
		S1.setname("Argho");
		S1.setcreditcom(35);
		S1.display();
		S1.scholarship();
		Stud S2=new Stud(321,"Joy", 3.87,56);
		S2.display();
		S2.scholarship();
	}


}