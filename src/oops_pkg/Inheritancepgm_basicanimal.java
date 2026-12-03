package oops_pkg;
class BasicAnimal{
	public void eat()
	{
		System.out.println("Eat Method ");
	}
	public void sleep() 
	{
		System.out.println("sleep Method ");
	}
}
 
class Monkey extends BasicAnimal{
	public void jump()
	{
		System.out.println("jump Method");
	}
	public void bite()
	{
		System.out.println("byte Method ");
	}	
}
class  Human extends Monkey{
	public void speak()
	{
		System.out.println("speak Method");
	}
}
public class Inheritancepgm_basicanimal {

	public static void main(String[] args) {
		
		Human h=new Human();
		h.speak();
		h.jump();
		h.bite();
		h.eat();
		h.sleep();
	}
}
