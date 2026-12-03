package oops_pkg;

public class Student {
	 int studentId;
	    String studentName;

	    public Student(int studentId, String studentName) {
	        this.studentId = studentId;
	        this.studentName = studentName;
	    }

	    public void printDetails() {
	        System.out.println("Student name : " + studentName);
	        System.out.println("Student id : " + studentId);
	    }

	    public static void main(String[] args) {
	        Student stu1 = new Student(101, "athu");
	        stu1.printDetails();
	        
	        Student stu2=new Student(102,"anu");
	        stu2.printDetails();
	}

}
