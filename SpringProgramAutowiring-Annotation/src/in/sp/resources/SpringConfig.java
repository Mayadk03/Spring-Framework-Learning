package in.sp.resources;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.sp.beans.Address;
import in.sp.beans.Student;
import in.sp.beans.Subjects;

@Configuration
public class SpringConfig {
	@Bean
	public Address createAddress() {
		Address address = new Address();
		address.setCity("pune");
		address.setPincode(5858);
		address.setHouseno(10);
		return address;
	}
	
	@Bean
	public Address createAddress1() {
		Address address = new Address();
		address.setCity("pune1");
		address.setPincode(5858);
		address.setHouseno(10);
		return address;
	}
	
	@Bean
	public Subjects createSubjects() {
		Subjects subjects = new Subjects();
		List<String> list = new ArrayList<>();
		list.add("Math");
		list.add("Science");
		list.add("english");
		subjects.setSubjects(list);
		return subjects;
	}
	
	@Bean
	public Student createStudent() {
		Student student = new Student();
		student.setName("Rahul");
		return student;
	}
}
