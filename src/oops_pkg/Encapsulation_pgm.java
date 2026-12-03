package oops_pkg;

public class Encapsulation_pgm {

	
	private int  stdId;
	private String stName;
	private int stAge;
	
	
	public int getStdId() {
		return stdId;
	}


	public void setStdId(int stdId) {
		this.stdId = stdId;
	}


	public String getStName() {
		return stName;
	}


	public void setStName(String stName) {
		this.stName = stName;
	}


	public int getStAge() {
		return stAge;
	}


	public void setStAge(int stAge) {
		this.stAge = stAge;
	}


	public static void main(String[] args) {
		Encapsulation_pgm ob=new Encapsulation_pgm();
		
	
		ob.setStdId(101);
		
		ob.getStAge();
		
System.out.println(ob.getStdId());
	}

}
