package control_statement_pgm;

import java.util.Scanner;

public class Reverse_pgm {

	public static void main(String[] args) {
		

		
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Enter a number");
		        int n = sc.nextInt();            // example: 3456

		        int rev = 0;
                int rem = 0;
		        while (n > 0) 
		        {
		            rem = n % 10;          // last digit
		            rev = rev * 10 + rem;      // add digit to reverse
		            n = n / 10;                  // remove last digit
		        }

		        System.out.println("Reverse = " + rev);
		      //  System.out.println("Reversed number is:"+rev);

		        
		    
	}

}
