package practice_pkg;

import java.util.Scanner;

public class Sum_even_and_odd {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
	        System.out.println("How many integers?");
	        int count = sc.nextInt();           // example: 5

	        int evenSum = 0;
	        int oddSum = 0;

	        for (int i = 1; i <= count; i++) {
	            System.out.println("Enter integer " + i);
	            int x = sc.nextInt();

	            if (x % 2 == 0) {
	                evenSum = evenSum + x;      // even number
	            } else {
	                oddSum = oddSum + x;        // odd number
	            }
	        }

	        System.out.println("Sum of even numbers = " + evenSum);
	        System.out.println("Sum of odd numbers = " + oddSum);

	}

}
