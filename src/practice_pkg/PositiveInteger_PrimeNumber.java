package practice_pkg;

import java.util.Scanner;

public class PositiveInteger_PrimeNumber {

	public static void main(String[] args) {
		   Scanner sc = new Scanner(System.in);
	        System.out.println("Enter a positive integer");
	        int n = sc.nextInt();               // example: 7

	        boolean isPrime = true;             // assume prime first

	        if (n <= 1) {
	            isPrime = false;                // 0 and 1 are not prime
	        } else {
	            for (int i = 2; i <= n / 2; i++) {
	                if (n % i == 0) {           // divisible, so not prime
	                    isPrime = false;
	                    break;                  // no need to check further
	                }
	            }
	        }

	        if (isPrime) {
	            System.out.println(n + " is a prime number");
	        } else {
	            System.out.println(n + " is not a prime number");
	        }

	}

}
