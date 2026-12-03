package oops_pkg;

public class Employee {
	
	 int employeeId;
	    String employeeName;
	    String employeeDesignation;
	    
	   public void displayDetails() {
	        System.out.println("Employee ID: " + employeeId);
	        System.out.println("Employee Name: " + employeeName);
	        System.out.println("Employee Designation: " + employeeDesignation);
	       
	    }

	public static void main(String[] args) {
		
		  Employee emp1 = new Employee();
		  emp1.employeeId=101;
				  emp1.employeeName="Ved";
	       emp1.employeeDesignation="Doctor";
	       
	       emp1.displayDetails();
	       
	       Employee emp2 = new Employee();
			  emp2.employeeId=102;
					  emp2.employeeName="RigVed";
		       emp2.employeeDesignation="Doctor"; 
	       

	        emp2.displayDetails();

	}

}
