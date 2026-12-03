package oops_pkg;


abstract class Car{
	abstract public void speed();
	abstract public void mileage();
	
}
class kia extends Car{

	@Override
	public void speed() {
		System.out.println("kia speed");
		
	}

	@Override
	public void mileage() {
		System.out.println("kia milleage");
		
	}
	
}

class Honda extends Car{

	@Override
	public void speed() {
		System.out.println("Honda speed");
		
	}

	@Override
	public void mileage() {
		System.out.println("Honda millege");
		
	}
	
}
public class Abstraction_pgm {

	public static void main(String[] args) {
		kia ob = new kia();
		ob.speed();
		ob.mileage();

	}

}
