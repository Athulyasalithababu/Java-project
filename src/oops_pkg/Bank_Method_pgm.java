package oops_pkg;

import java.util.Scanner;

interface Bank {
	  public void accountdetails();
	  public void balance();
	    public void withdraw();
	    public void deposit();
	    
	}
class FED implements Bank {
    Scanner sc = new Scanner(System.in);
    int balance = 100000;
    int accntNum;
    int withdraw;
    int deposit;
    String bankName = "FED";

    @Override
    public void accountdetails()
    {
        System.out.println("Enter your account number : ");
        accntNum = sc.nextInt();
        System.out.println("Your account details : " + accntNum + bankName + " Balance = " + balance);
    }

    @Override
    public void balance() {
        System.out.println("Your current balance is :" + balance); // 100000
    }

    @Override
    public void withdraw() {
        System.out.println("Enter the amount for withdrawal : ");
        withdraw = sc.nextInt(); // 25000
        balance = balance - withdraw; // 100000-25000=75000
        System.out.println("Your final balance is : " + balance);
    }

    @Override
    public void deposit() {
        System.out.println("Enter deposit amount : ");
        deposit = sc.nextInt(); // 50000
        balance = balance + deposit; // 75000+50000=125000
        System.out.println("Your final balance is : " + balance);
    }

		
	}

public class Bank_Method_pgm {

	public static void main(String[] args) {
		
		FED ob = new FED();
		 ob.accountdetails();
	        ob.balance();
	        ob.withdraw();
	        ob.deposit();

	}

}
