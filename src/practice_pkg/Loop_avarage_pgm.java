package practice_pkg;

import java.util.Scanner;

public class Loop_avarage_pgm {

	public static void main(String[] args) {
		  Scanner sc = new Scanner(System.in);

	        int sum = 0;                        // outside the loop

	        for (int i = 1; i <= 10; i++) {
	            System.out.println("Enter integer " + i);
	            int x = sc.nextInt();
	            sum = sum + x;                  // add each number
	        }

	        double avg = sum / 10.0;            // 10.0 gives a decimal answer
	        System.out.println("Average = " + avg);

	}

}
