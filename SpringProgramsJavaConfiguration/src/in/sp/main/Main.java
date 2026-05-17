package in.sp.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import in.sp.beans.Student;
import in.sp.resources.JavaConfigurationFile;
public class Main {
public static void main(String[] args) {
	ApplicationContext context = new AnnotationConfigApplicationContext(JavaConfigurationFile.class);
	Student std1  = (Student) context.getBean("stdId1");
	System.out.println(std1.getEmail());
	System.out.println(std1.getName());
	System.out.println(std1.getRollNo());
}
}
