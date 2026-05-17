package in.sp.resources;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.sp.beans.Student;
@Configuration
public class JavaConfigurationFile {
	@Bean("stdId1")
	public Student createStudent() {
		
		Student std1 = new Student();
		
		std1.setEmail("amit@gmail.com");
		std1.setName("amit");
		std1.setRollNo(103);
		
		return std1;
	}
}
