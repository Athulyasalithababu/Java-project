package oops_pkg;
class Student1 {
    private int mark = 80;
    int age = 20;
    protected String name = "A";
    public void show() {
        System.out.println(mark);
    }
}


public class Access_Modifier {

	public static void main(String[] args) {
		Student1 s = new Student1();
        System.out.println(s.age);    // works (default, same package)
        System.out.println(s.name);   // works (protected, same package)
        s.show();                     // works (public)
       //System.out.println(s.mark);   // ERROR (private)

	}

}
