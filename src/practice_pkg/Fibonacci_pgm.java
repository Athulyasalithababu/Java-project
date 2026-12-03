package practice_pkg;

import java.util.Scanner;

public class Fibonacci_pgm {

	public static void main(String[] args) {
		
		 Scanner sc = new Scanner(System.in);
	        System.out.println("Enter number of terms");
	        int n = sc.nextInt();               // example: 8

	        int first = 0;
	        int second = 1;

	        for (int i = 1; i <= n; i++)
	        {
	            System.out.print(first + " ");  // print current term
	            int next = first + second;      // add the last two numbers
	            first = second;                 // shift forward
	            second = next;
	        }

	}

}
