import java.lang.*;
public class Start
{
	public static void main(String []args)
	{
		Cricketer C1=new Cricketer();
		C1.setName("Argho");
		C1.setTotalMatch(10);
		C1.setTotalRun(100);
		C1.setTotalWkt(20);
		System.out.println("Name: "+C1.getName());
		System.out.println("Total Match: "+C1.getTotalMatch());
		System.out.println("Total Run: "+C1.getTotalRun());
		System.out.println("Total Wicket: "+C1.getTotalWkt());
		System.out.println("Average Run: "+C1.avgRun());
		System.out.println("Average Wicket: "+C1.avgWkt());
		C1.statistics();
		Cricketer C2=new Cricketer("Joy", 20, 200, 30);
		C2.display();
		C2.statistics();
		Footballer F1=new Footballer("Asif",30,12,18);
		F1.display();
		System.out.println("Average Goal: "+F1.avgGoal());
		System.out.println("Average Assist: "+F1.avgAssist());
		
		Footballer F2=new Footballer();
		F2.setName("Roni");
		F2.setTotalMatch(30);
		F2.setTotalGoal(10);
		F2.setTotalAssist(20);
		F2.display();
		F2.statistics();
		
		
		
		
		
		
		
		
	}
}