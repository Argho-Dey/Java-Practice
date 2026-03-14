import java.lang.*;
public class Cricketer extends Player
{
	private int totalRun;
	private int totalWkt;
	public Cricketer()
	{
		System.out.println("Empty Crickter");
	}
	public Cricketer(String name, int totalMatch, int totalRun, int totalWkt)
	{
		super(name, totalMatch);
	 System.out.println("Param Crickter");
	 setTotalRun(totalRun);
	 setTotalWkt(totalWkt);
	}
	public void setTotalRun(int totalRun)
	{
		if (totalRun>0)
		{
			this.totalRun=totalRun;
		}
		else
		{
					System.out.println("invalid");
		}
	}
	public void setTotalWkt(int totalWkt)
	{
		this.totalWkt=totalWkt;
	}
	public int getTotalRun()
	{
		return totalRun;
	}
	public int getTotalWkt()
	{
		return totalWkt;
	}
	public void display()
	{
		super.display();
		System.out.println("Total Run: "+totalRun);
		System.out.println("Total Wicket: "+totalWkt);
	}
	public double avgRun()
	{
		double avgR=(double)totalRun/getTotalMatch();
		return avgR;
	}
	public double avgWkt()
	{
		double avgW=(double)totalWkt/getTotalMatch();
		return avgW;
	}
	public void statistics()
	{
		System.out.println("Average Run: "+avgRun());
		System.out.println("Average Wicket: "+avgWkt());
	}
	
	
}