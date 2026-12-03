package oops_pkg;

import java.util.Scanner;

interface BankApplication {
    Scanner sc = new Scanner(System.in);

   public void accountdetails();
    public void withdraw();
    public void deposit();
    public void balance();
}

class SBI implements BankApplication {
    double bal = 100000;

    public void accountdetails() {
        System.out.println("Bank: SBI");
        System.out.println("Account Name: Anil Kumar");
        System.out.println("Account Number: 1234567890");
    }

    public void withdraw() {
        System.out.print("Enter withdrawal amount: ");
        double amount = sc.nextDouble();
        if (amount <= bal) {
            bal = bal - amount;
            System.out.println("Final balance: " + bal);
        } else {
            System.out.println("Insufficient balance");
        }
    }

    public void deposit() {
        System.out.print("Enter deposit amount: ");
        double amount = sc.nextDouble();
        bal = bal + amount;
        System.out.println("Final balance: " + bal);
    }

    public void balance() {
        System.out.println("Available balance: " + bal);
    }
}

class Fed implements BankApplication {
    double bal = 100000;

    public void accountdetails() {
        System.out.println("Bank: Federal Bank");
        System.out.println("Account Name: Meera Nair");
        System.out.println("Account Number: 9876543210");
    }

    public void withdraw() {
        System.out.print("Enter withdrawal amount: ");
        double amount = sc.nextDouble();
        if (amount <= bal) {
            bal = bal - amount;
            System.out.println("Final balance: " + bal);
        } else {
            System.out.println("Insufficient balance");
        }
    }

    public void deposit() {
        System.out.print("Enter deposit amount: ");
        double amount = sc.nextDouble();
        bal = bal + amount;
        System.out.println("Final balance: " + bal);
    }

    public void balance() {
        System.out.println("Available balance: " + bal);
    }
}


public class Bank_pgm {

	public static void main(String[] args) {
		
		 BankApplication ob = new SBI();
	        ob.accountdetails();
	        ob.withdraw();
	        ob.deposit();
	        ob.balance();

	        BankApplication ob2 = new Fed();
	        ob2.accountdetails();
	        ob2.withdraw();
	        ob2.deposit();
	        ob2.balance();
	}

}
