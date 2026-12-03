package practice_pkg;

import java.util.Scanner;

public class Reverse_pgm {

	public static void main(String[] args) {
		

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number");
        int n = sc.nextInt();            // example: 12345

        int rev = 0;
        int rem = 0;
        while (n > 0) 
        {
            rem = n % 10;          
            rev = rev * 10 + rem;      
            
            n = n / 10;                  
        }

        
       System.out.println("Reversed number is:"+rev);
       sc.close();

	}

}
