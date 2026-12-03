package oops_pkg;
class Member {
	String name ;
	int Age;
	long phoneno ;
	String address;
	int salary;
public void printDetails() {
	System.out.println("Name="+name);
	System.out.println("Age="+Age);
	System.out.println("phoneno="+phoneno);
	System.out.println("address="+address);
	System.out.println("salary="+salary);
}
}
class Employee1 extends Member {
	String memberspecialization;
}
class Manager extends Member{
	String department;
}
public class Hierarchical_inheritance_pgm {

	public static void main(String[] args) {
	
Employee1 e=new Employee1();
e.name ="Sweety";
e.Age=25;
e.phoneno = 985461258;
e.address="kozhikode";
e.salary=25000;
e.printDetails();
System.out.println(e.memberspecialization="Testing");

Manager m=new Manager();
m.name ="Anu";
m.Age=29;
m.phoneno = 885461258;
m.address="kannur";
m.salary=35000;
m.printDetails();
System.out.println(m.department="QA");
	}

}
