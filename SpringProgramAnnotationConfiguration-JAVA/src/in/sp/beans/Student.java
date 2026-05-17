package in.sp.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {
	
	@Value("Maya")
	private String name;
	
	@Value("90")
	private float marks;
	
	@Value("maya@gmail.com")
	private String email;
	
	//setters and getters
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public float getMarks() {
		return marks;
	}
	
	public void setMarks(float marks) {
		this.marks = marks;
	}
	
	public String getEmail() {
		return email;
	}
	
	public void setEmail(String email) {
		this.email = email;
	}
	
	public void display() {
		System.out.println("Name : "+ name);
		System.out.println("Marks : "+ marks);
		System.out.println("Email : "+ email);
	}
}
