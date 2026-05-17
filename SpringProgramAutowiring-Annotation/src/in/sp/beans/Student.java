package in.sp.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class Student {
	private String name;
	
	@Autowired
	@Qualifier("createAddress1")
	private Address address;
	
	@Autowired
	private Subjects subjects;
	
	public void setName(String name) {
		this.name = name;
	}
	
	
	public void display() {
		System.out.println(name);
		System.out.println(address);
		System.out.println(subjects);
	}
}
