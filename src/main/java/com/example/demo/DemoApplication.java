package com.example.demo;

import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepo;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication implements CommandLineRunner {

	private final StudentRepo studentRepo;

	public DemoApplication(StudentRepo studentRepo) {
		this.studentRepo = studentRepo;
	}

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);

//		System.out.println("hello to learn spring boot");
	}

	@Override
	public void run(String... args) {

		Student st = new Student();
		st.setName("Ritik Kumar");
		st.setMarks(87.5);

		studentRepo.save(st);

		System.out.println("Student saved successfully!");
	}

}
