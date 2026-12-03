package oops_pkg;

interface BikeAccelaration{
	public void bikAcc();
}
interface Bike extends BikeAccelaration{
	public void wheels();
	//BikAcc
}


class Yamaha implements Bike{

	@Override
	public void bikAcc() {
		System.out.println("speed");
		
	}

	@Override
	public void wheels() {
		System.out.println("Mileage");
		
	}
	
}
public class Interface_pgm {

	public static void main(String[] args) {
	Bike ob = new Yamaha();
	ob.bikAcc();
	ob.wheels();

	}

}
