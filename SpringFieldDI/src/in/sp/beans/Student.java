package in.sp.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class Student {
	@Value("Maaaaa")
	private String name;
	@Autowired
	private Address address;
	public void display() {
		System.out.println("Name : "+ name);
		System.out.println(address);
	}
}
