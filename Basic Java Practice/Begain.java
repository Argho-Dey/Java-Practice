import java.lang.*;
public class Begain
{
	public static void main(String[]args)
	{
		System.out.println("Teacher Information");
		Teacher T1= new Teacher();
		T1.setname("Argho Dey");
		T1.setid(2345);
		T1.setsalary(20000);
		T1.display();
		T1.yearlySalary();
		T1.yearlySalaryWithBonus();
		
		Teacher T2 = new Teacher("Joy",3210,30000);
		T2.display();
		T2.yearlySalary();
		T2.yearlySalaryWithBonus();
	}
	
	
}