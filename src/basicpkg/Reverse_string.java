package basicpkg;

import java.util.Scanner;

public class Reverse_string {

	public static void main(String[] args) {
		//Reverse String
		

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string:");
        String str = sc.next();

        String rev = "";

        char[] c = str.toCharArray();

        for (int i = c.length - 1; i >= 0; i--) {
            rev = rev + c[i];
        }

        System.out.println("Reversed string = " + rev);

        
    


	}

}
