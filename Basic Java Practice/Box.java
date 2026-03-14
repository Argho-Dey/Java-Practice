import java.lang.*;
public class Box
{
	private double length;
	private float width;
	private int hight;
	public Box()
	{
		System.out.println("This is default constractor");
	}
	public Box(double length,float width,int hight)
	{
		this.length=length;
		this.width=width;
		this.hight=hight;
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
	public static void main(String[]args)
	{
		Box b1=new Box();
		Box b2=new Box();
		b1.setlength(95.00);
		b1.setwidth(9.00F);
		b1.sethight(7);
		b2.setlength(9.3);
		b2.setwidth(1.7F);
		b2.sethight(8);
		System.out.println("b1 box length:"+ b1.getlength());
		System.out.println("b1 box width:"+ b1.getwidth());
		System.out.println("b1 box hight:"+ b1.gethight());
		System.out.println("b2 box lenth:"+ b2.getlength());
		System.out.println("b2 box width:"+ b2.getwidth());
		System.out.println("b2 box hight:"+ b2.gethight());
		
		
		
		
		
		
	}
}
