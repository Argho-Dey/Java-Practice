import java.lang.*;
public class Size
{
	private double length;
	private float width;
	private int hight;
	public Size()
	{
		System.out.println("This is default constractor");
	}
	public Size(double length,float width,int hight)
	{
		setlength(length);
		setwidth(width);
		sethight(hight);
		System.out.println("This is perametarized constractor");
	}
	public void setlength(double l)
	{
		length=l;
	}
	public double getlength()
	{
		return length;
	}
	public void setwidth(float w)
	{
		width=w;
	}
	public float getwidth()
	{
		return width;
	}
	public void sethight(int h)
	{
		hight=h;
	}
	public int gethight()
	{
		return hight;
	}
	public void display()
	{
		System.out.println("length:"+length);
		System.out.println("width:"+width);
		System.out.println("hight:"+hight);
		
	}
	public static void main(String[]args)
	{
		Size b1=new Size();
		Size b2=new Size(9.3,1.7F,8);
		b1.setlength(95.00);
		b1.setwidth(9.00F);
		b1.sethight(7);
		b1.display();
		b2.display();	
	}
}
