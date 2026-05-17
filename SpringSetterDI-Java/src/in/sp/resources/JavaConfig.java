package in.sp.resources;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.sp.beans.Address;
import in.sp.beans.Student;

@Configuration
public class JavaConfig {
	@Bean
	public Address createAddress() {
		Address address = new Address();
		address.setCity("pune");
		address.setHouseNo(123);
		address.setPincode(585419);
		return address;
	}
	
	@Bean
	public Student createStudent() {
		Student student =  new Student();
		student.setAddress(createAddress());
		student.setName("maya");
		student.setRollno(134);
		
		return student;
	}
}
