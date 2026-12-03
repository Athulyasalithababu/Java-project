package oops_pkg;

class Dog
{
	public void dogMethod()
	{
		System.out.println("Dog Details");
		
	}
}

class BabyDog extends Dog{
	public void babyMethod()
	{
		System.out.println("Baby Dog Details");
	}
	
}

class Pup extends BabyDog{
	public void pupMethod()
	{
		System.out.println("Pup Details");
	}
}
public class Multi_level_inheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Pup ob=new Pup();
		ob.dogMethod();
		ob.pupMethod();
		ob.babyMethod();
					
	}

}
