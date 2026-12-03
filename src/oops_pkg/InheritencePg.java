package oops_pkg;

//single level inheritence

class Parent{
	int age;
	
	public void famName ()
	
	{
		System.out.println("Family Name");
	}
}

class Child extends Parent{
	
	public void insta()
	{
		System.out.println("insta profile");
	}
}
public class InheritencePg {

	public static void main(String[] args) {
		Child ob=new Child();	
		ob.insta();
		ob.famName();

	}

}
