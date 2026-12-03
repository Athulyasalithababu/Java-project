package control_statement_pgm;

public class Nested_if_pgm {

	public static void main(String[] args) {
		int age =25, weight =65;
		if(age>=18) //15>18
		{
			if(weight>=50)
			{System.out.println("Eligible for blood donation");}
			else
			{System.out.println("Not eligible : under weight");}
		
		}
		else 
		{System.out.println("Not eligible : minor");}
	}

}
