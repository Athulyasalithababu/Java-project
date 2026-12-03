package control_statement_pgm;

public class Switch_Calcultaor_pgm {

	public static void main(String[] args) {
		// Switch statement
		
		int a=20;
		int b=5;
		char op ='%';
		switch(op)
		
		
		{
		
		case '+': System.out.println("+="+(a+b));
		
		break;
		case '-': System.out.println("-="+(a-b));
		break;
		case '*': System.out.println("*="+(a*b));	
		break;
		case '/': System.out.println("/="+(a/b));
		break;
		case '%': System.out.println("%="+(a%b));
		default: System.out.println("invalid option");
		
		
		
		
		}

	}

}
