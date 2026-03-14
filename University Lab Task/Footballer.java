import java.lang.*;
public class Footballer extends Player
{
	private int totalGoal;
	private int totalAssist;
	public Footballer()
	{
		System.out.println("Empty Footballer");
	}
	public Footballer(String name, int totalMatch, int totalGoal, int totalAssist)
	{
		super(name, totalMatch);
	 System.out.println("Param Footballer");
	 setTotalGoal(totalGoal);
	 setTotalAssist(totalAssist);
	}
	public void setTotalGoal(int totalGoal)
	{
		if (totalGoal>0)
		{
			this.totalGoal=totalGoal;
		}
		else
		{
					System.out.println("invalid");
		}
	}
	public void setTotalAssist(int totalAssist)
	{
		this.totalAssist=totalAssist;
	}
	public int getTotalGoal()
	{
		return totalGoal;
	}
	public int getTotalAssist()
	{
		return totalAssist;
	}
	public void display()
	{
		super.display();
		System.out.println("Total Goal: "+totalGoal);
		System.out.println("Total Assist: "+totalAssist);
	}
	public double avgGoal()
	{
		double avgG=(double)totalGoal/getTotalMatch();
		return avgG;
	}
	public double avgAssist()
	{
		double avgA=(double)totalAssist/getTotalMatch();
		return avgA;
	}
	public void statistics()
	{
		System.out.println("Average Goal: "+avgGoal());
		System.out.println("Average Assist: "+avgAssist());
	}
	
	
}