import java.lang.*;
public class Car
{
	private String brand;
	private String model;
	private int year;
	public  Car(String brand, String model, int year)
	{
		this.brand=brand;
		this.model=model;
		this.year=year;
	}
	public void display()
	{
		System.out.println("Brand Name: "+brand);
		System.out.println("Model Name: "+model);
		System.out.println("year: "+year);
		
	}
public static void main(String []args)
{
	System.out.println("Car 1 deatails ");
	Car c1=new Car("Toyota", "Camry", 2022);
	c1.display();
	System.out.println("Car 2 deatails ");
	Car c2=new Car("Ford", "Mustang", 2024);
	c2.display();
}
}