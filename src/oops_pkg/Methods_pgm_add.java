package oops_pkg;

public class Methods_pgm_add {
	//method without return type  and without parameter
	public void add()
	{
		int a=10, b=20;
		int c= a+b;
				System.out.println(c);
	}
	
	
	// method with return type  and without parameter
	public int sub()
	{
		int d=40,e=30;
		int f=d-e;
		return f;
	}
	
	//method without return type  and with parameter
	
	public void mul(int a,int b)
	{
		int c=a*b;
				System.out.println(c);
		
	}
	//method with return type  and with parameter
	
	public int div(int a,int b)
	{
	int z= a/b;
		return z;
	}	
	public static void main(String[] args) {
		
		Methods_pgm_add ob=new Methods_pgm_add();
		ob.add();
		System.out.println(ob.sub());
		ob.mul(100, 50);
		System.out.println(ob.div(100, 50));
		
	}
}

