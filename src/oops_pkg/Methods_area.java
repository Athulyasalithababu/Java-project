package oops_pkg;

public class Methods_area {
	//without return type, without parameter
	public void square() 
	{
		int a=5;
		System.out.println("Square"+(a*a));			
	}
	
    //with return type, without parameter	
	public int rectangle()
	{
		int l=10, b=5;
		return l * b;
	}
	
	//without return type, with parameter
	public void triangle(double b,double h) //double is datatype(decimal)
	
	{
		System.out.println("triangle"+(0.5*b*h));
	}
	
	//with return type, with parameter
	public double circle(double r)
	
	{
		return 3.14*r*r;
	}

	public static void main(String[] args) {
	
      Methods_area ob=new Methods_area();
      ob.square();
      System.out.println("rectangle"+ ob.rectangle());
      ob.triangle(10, 4);
      System.out.println("circle"+ ob.circle(7));
      
	}

}
