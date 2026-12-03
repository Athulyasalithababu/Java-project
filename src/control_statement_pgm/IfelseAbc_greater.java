package control_statement_pgm;

public class IfelseAbc_greater {

	public static void main(String[] args) {
		int a = 40;
		int b = 60;
		int c = 30;

		if (a > b && a > c) {
		    System.out.println("a is greater");
		}
		else if (b > a && b > c) {
		    System.out.println("b is greater");
		}
		else {
		    System.out.println("c is greater");
		}

	}

}
