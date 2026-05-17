package in.sp.beans;

public class Student {
	private String name;
	private int rollno;
	private String email;
	
	public void setName(String name) {
		this.name = name;
	}
	
	public void setEmail(String email) {
		this.email = email;
	}
	
	public void setRollNo(int rollno) {
		this.rollno = rollno;
	}
	
	public String getName() {
		return name;
	}
	
	public String getEmail() {
		return email;
	}
	
	public int getRollNo() {
		return rollno;
	}
	
	public void display() {
		System.out.println("Name : "+ name);
		System.out.println("Roll No : "+ rollno);
		System.out.println("Email : "+ email);
	}
}
