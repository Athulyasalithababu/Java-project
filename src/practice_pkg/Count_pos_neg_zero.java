package practice_pkg;

import java.util.Scanner;

public class Count_pos_neg_zero {

	public static void main(String[] args) {
		
		 Scanner sc = new Scanner(System.in);

	        int pos = 0;
	        int neg = 0;
	        int zero = 0;
	        char choice;

	        do {
	            System.out.println("Enter a number");
	            int x = sc.nextInt();

	            if (x > 0) {
	                pos++;
	            } else if (x < 0) {
	                neg++;
	            } else {
	                zero++;
	            }

	            System.out.println("Do you want to continue? (y/n)");
	            choice = sc.next().charAt(0);

	        } while (choice == 'y' || choice == 'Y');

	        System.out.println("Positive = " + pos);
	        System.out.println("Negative = " + neg);
	        System.out.println("Zeros = " + zero);

	}

}
