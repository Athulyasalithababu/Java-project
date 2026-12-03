package oops_pkg;

public class Exceptionhandling {

	public static void main(String[] args) {

try {
	int a=10,b=0;
	int c= a/b;
	System.out.println(c);
}
catch(Exception e) {
	System.out.println(e.getMessage());
}

System.out.println("Hello");
String s= "hello";
int sLength=s.length();
System.out.println(sLength);

try {
	String j= null;
	int jLength=j.length();
	System.out.println(jLength);
	
}
catch(NullPointerException el)
{
	System.out.println(el.getMessage());
}
	System.out.println("hi");
	int ar[]=new int[2];
	ar[0]=10;
	ar[1]=20;
	ar[2]=30;
	
	}

}
