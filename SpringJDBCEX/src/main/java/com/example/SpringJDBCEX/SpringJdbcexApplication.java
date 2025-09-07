package com.example.SpringJDBCEX;

import com.example.SpringJDBCEX.model.Student;
import com.example.SpringJDBCEX.service.StudentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;

import java.util.List;

@SpringBootApplication
public class SpringJdbcexApplication {

	public static void main(String[] args) {
		ApplicationContext context =SpringApplication.run(SpringJdbcexApplication.class, args);

		Student s = context.getBean(Student.class);
		s.setRollNum(101);
		s.setName("Navin");
		s.setMarks(78);
		StudentService service = context.getBean(StudentService.class);
		service.addStudent(s);
		List<Student> students =service.getStudents();
		System.out.println(students);
	}

}
