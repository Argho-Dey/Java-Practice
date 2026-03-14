import java.lang.*;
public class Teacher
{
	private String name;
	private int id;
	private double salary;
	public Teacher()
	{
		
		System.out.println("Empty Cons");
	}
	public Teacher(String name,int id, double salary)
	{
		System.out.println("Parm Cons");
		setname(name);
		setid(id);
		setsalary(salary);
		
	}
	public void setname(String name)
	{
		this.name =name;
	}
	public void setid(int id)
	{
		this.id =id;
	}
	public void setsalary(double salary)
	{
		if (salary>0)
		{this.salary =salary;}
	else 
	{
		System.out.println("Invalid");
	}
	}
	public String getname()
	{
		return name;
	}	
	public int getid()
	{
		return id;
	}
	public double getsalary()
	{
		return salary;
	}
	public void display()
	{
		System.out.println("Name: " +name);
		System.out.println("Id: " +id);
		System.out.println("Salary: " +salary);
	}
	public void yearlySalary()
	{
		double yearlySalary = salary*12;
		System.out.println("Yearly salary: "+yearlySalary);
	}
	public void yearlySalaryWithBonus()
	{
		double bonus = salary * 0.5;
		double ySalBonus = (salary*12) + (2*bonus);
		System.out.println("Yearly Salay with Bonus :"+ySalBonus);
	}
	
}