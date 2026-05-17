package in.sp.resources;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.sp.beans.Address;
import in.sp.beans.Student;

@Configuration
public class SpringConfig {
	
	@Bean
	public Address createAddress() {
		Address address = new Address("Mumbai", 585419, 123);
		return address;
	}
	@Bean
	public Student creaStudent() {
		Student student = new Student("maya", createAddress());
		return student;
	}
}
