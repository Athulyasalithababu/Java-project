package control_statement_pgm;

import java.util.Scanner;

public class Scanner_Armstrong_pgm {

	public static void main(String[] args) {
		
		
		Scanner sc= new Scanner(System.in);
		
		System.out.print("Enter a number:");
		 int n= sc.nextInt();//153 150%10=3
		 int temp=n;
		
		 int sum = 0;
		int rem;
		
		 while ( n>0) //153>0 15>0 1>0
		 {
		rem = n%10; //153%10=3  15%10=5 1%10=1
				
		 sum= sum + rem*rem*rem; //0+27=27+5*5*5=152 152+1*1*1=153
		 
		 n=n/10; //153/10=15 15/10 1/10
		 
		 }
				 
     if (temp==sum)
    {
	System.out.println("Entered num is an armstrong number");
      }
   else
   {
	System.out.println("not an armstrong number");
        }


	}

}
