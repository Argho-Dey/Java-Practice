import java.lang.*;
public class Chatro extends Person
{
	private double cgpa;
public Chatro()
{
	System.out.println("empty");
}
public Chatro(String name, int age, double cgpa)
{
	super(name, age);
	System.out.println("para");
	setCgpa(cgpa);
}
public void setCgpa(double cgpa)
{
	if (cgpa>=0 && cgpa<=4)
	{this.cgpa=cgpa;}
else
{System.out.println("invalid");}
}
public double getCgpa()
{
	return cgpa;
}
public void dis()
{
	super.display();
	System.out.println("cgpa: "+cgpa);
}
}
