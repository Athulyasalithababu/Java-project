package basicpkg;

public class Operator_pgm {

	public static void main(String[] args) {
		// operators
		//arithmetic operators + - * / %
		int a=40, b=20;
		System.out.println("value of a+b="+(a+b));//40+20
		System.out.println("value of a-b="+(a-b));
		System.out.println("value of a*b="+(a*b));
		System.out.println("value of a/b="+(a/b));
		System.out.println("value of a%b="+(a%b));
		

		//relational operators ==,>,<,>=,<=	,!=

		
		System.out.println("value of a==b:"+ (a==b));
		System.out.println("value of a>b:"+ (a>b));
		System.out.println("value of a<b:"+ (a<b));
		System.out.println("value of a>=b:"+ (a>=b));
		System.out.println("value of a<=b:"+ (a<=b));
		System.out.println("value of a!=b:"+ (a!=b));
	
		
		
		//assignment operators
		int c=a;//40
		
		System.out.println("value of a+=b :"+(a+b));//a=a+b
		System.out.println("value of a-=b:"+(a-b));
		System.out.println("value of a*=b:"+(a*b));
		System.out.println("value of a/=b:"+(a/b));
		
		
		//logical operators &&,//,!
		
		String userName = "Abc";
		String passWord = "Abc123";
		
		System.out.println(userName=="Abcd" && passWord=="Abc123");
		System.out.println(userName=="Abcd" || passWord=="Abc123");
				System.out.println(!(userName=="Abcd"));
				
				
				
		//unary operators : ++= increment by 1, --=decrement by 1
				int  x=5;
		System.out.println(x++); //post increment
		System.out.println(x);   
		System.out.println(x--);   //post decrement
		System.out.println(x);
		
		System.out.println(++x);  //pre increment
		System.out.println(--x);
		
		//ternary operator
		//variable name= condition?"exp1":"exp2"
		
		int c1=10 , c2=20; // 10>20
		String s=c1>c2?"c1 is greater":"c2 is greater";
		System.out.println(s);
		
		
		
		
		

	}

}






  
