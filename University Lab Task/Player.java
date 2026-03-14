import java.lang.*;
public class Player
{
	private String name;
	private int totalMatch;
	public Player()
	{
		System.out.println("Empty Player");
	}
	public Player(String name, int totalMatch)
	{
		System.out.println("Param Player.");
		setName(name);
		setTotalMatch(totalMatch);
	}
	public void setName(String name)
	{
		this.name=name;
	}
	public void setTotalMatch(int totalMatch)
	{
		if (totalMatch>0)
		{
			this.totalMatch=totalMatch;
		}
		else
		{
			System.out.println("invalid");
		}
	}
	public String getName()
	{
	return name;
	}
	public int getTotalMatch()
	{
		return totalMatch;
	}
	public void display()
	{
		System.out.println("Name: "+name);
		System.out.println("Total Match: "+totalMatch);
	}
}