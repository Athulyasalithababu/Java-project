package oops_pkg;


	class Animal {
		public void eatMethod() 
		{
			System.out.println("Eat Method");
		}
		public void sleepMode()
		{
			System.out.println("Sleepmode Method");
		}
	}
	class Lion extends Animal {
		public void lionMethod ()
		{
			System.out.println("Lion Method");
			
		}
	}
class Tiger extends Animal{
	public void tigerMethod()
	{
		System.out.println("Tiger Method");
	}
}
	
public class Hierarchical_inheritance {
public static void main(String[] args) {
		
Lion ob=new Lion();
ob.eatMethod();
ob.lionMethod();

Tiger obl=new Tiger();
obl.tigerMethod();
obl.eatMethod();
obl.sleepMode();
	}

}
