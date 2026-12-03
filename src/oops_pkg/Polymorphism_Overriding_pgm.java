package oops_pkg;
class Parentt{
	public void job()
	{
		System.out.println("Doctor");
		}

public void edu()
{
	System.out.println("MD");
	}
}

class Son extends Parentt{

	@Override
	public void job() {
		
		System.out.println("Engineer");
			super.job();
		}
		
	

	@Override
	public void edu() {
		System.out.println("Btech");
		super.edu();
	}
	
	
	
	}
	

public class Polymorphism_Overriding_pgm {
	

	public static void main(String[] args) {
		
Son ob =new Son();
ob.job();
ob.edu();


	}

}
