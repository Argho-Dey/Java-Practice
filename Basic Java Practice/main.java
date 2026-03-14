import java.lang.*;
public class main
{
	public static void main(String []args)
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
	
	
		Size b1=new Size();
		Size b2=new Size(9.3,1.7F,8);
		b1.setlength(95.00);
		b1.setwidth(9.00F);
		b1.sethight(7);
		b1.display();
		b2.display();	
	}



}