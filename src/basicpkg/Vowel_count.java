package basicpkg;

import java.util.Scanner;

public class Vowel_count {

	public static void main(String[] args) {
		// Vowel count
		  Scanner sc = new Scanner(System.in);
		  System.out.println("Enter a string:");
		  String s=sc.next();
		  char[] c=s.toCharArray();
		  int vowelcount=0;
		  for (char temp :c)
		  {
			  if(temp == 'a' || temp == 'e' || temp == 'i' || temp == 'o' || temp == 'u')
				  
			  {
				  vowelcount++;
			  }
		  }
		  System.out.println("Total no of vowels in entered srting : "+vowelcount);

	}

}
