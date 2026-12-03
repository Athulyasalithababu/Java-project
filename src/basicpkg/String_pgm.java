package basicpkg;


public class String_pgm {

	public static void main(String[] args) {
		// String Method
		
		String s ="Hello";
		String s1 ="Aug batch";
		String s2 ="Hello";
		
		System.out.println(s+s1);
		
		//concat()
		
		System.out.println(s.concat (s1));
		
		
	//	equals()
		System.out.println(s.equals(s1));
		System.out.println(s.equalsIgnoreCase(s2));
		
		//toUpperCases() & 	LowerCases
		
		System.out.println(s2.toUpperCase());
		System.out.println(s.toLowerCase());
		
		//length ()
		
		System.out.println(s.length());
		
		//contains()
		
		System.out.println(s1.contains(s));
		
		//trim()
		
		String s3 = "     hi";
		
		System.out.println(s3);
		System.out.println(s3.trim()); 
		
		
		//replace
		
		String s4 ="Hello World";
		
		System.out.println(s4.replace("Hello","Hi"));
		
		//startsWith &endsWith
		
		System.out.println(s4.startsWith("Hello"));
		System.out.println(s4.endsWith("World"));
		
		
		//toCharArray()
		
		char[]c=s4.toCharArray(); // H E L L O
		
		//for-each loop
		
		for (char temp:c)
		{
			System.out.println(temp);
			
		}
			

		//split()
		
		String  greet = "Welcome To Luminar";
		String [] grt=greet.split("");
		
		for(String temp:grt)
		{
			System.out.println(temp);
		}
		
		
	     
		
	}

}
