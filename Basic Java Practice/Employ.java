import java.lang.*;
public class Employ extends Person
{
	private double salary;
public Employ()
{
	System.out.println("empty");
}
public Employ(String name, int age, double salary)
{
	super(name, age);
	System.out.println("para");
	setSalary(salary);
}
public void setSalary(double salary)
{
	if (salary>=0)
	{this.salary=salary;}
else
{System.out.println("invalid");}
}
public double getSalary()
{
	return salary;
}
public void dis()
{
	super.display();
	System.out.println("Salary: "+salary);
}
}
