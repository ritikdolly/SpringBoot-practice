package com.example.demo;

import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class DemoApplication implements CommandLineRunner {

    Scanner sc = null;

    private final StudentRepo studentRepo;

    public DemoApplication(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);


    }

    @Override
    public void run(String... args) {


        sc = new Scanner(System.in);
        while (true) {
            System.out.println("***** operations ******");
            System.out.println("presss 1: to add student");
            System.out.println("presss 2: to update student");
            System.out.println("presss 3: to delete student");
            System.out.println("presss 4: to get student");
            System.out.println("presss 5: to get all student");
            System.out.println("presss 6: to Exit");

            System.out.println("enter above operation: ");

            int n = sc.nextInt();
            sc.nextLine();
            switch (n) {
                case 1:
                    add();
                    break;
                case 2:
                    update();
                    break;
                case 3:
                    delete();
                    break;
                case 4:
                    getOneStudnet();
                    break;
                case 5:
                    getAllStudnet();
                    break;
                case 6:
                    System.out.println("thankyou to using this");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid operation!");
            }
        }
    }

    void add() {
        Student st = new Student();
        System.out.println("enter student name: ");
        st.setName(sc.nextLine());
        System.out.println("enter student mark: ");
        st.setMarks(sc.nextDouble());
		sc.nextLine();

        studentRepo.save(st);

        System.out.println("Student saved successfully!");
    }

    void update() {
        System.out.println("Enter name you want to update:");
        String name = sc.nextLine();
        Student st = studentRepo.findByName(name)
                .orElse(null);

        if (st != null) {
            System.out.println("Enter name correct name");
            String chanName = sc.nextLine();
            st.setName(chanName);
            studentRepo.save(st);
            System.out.println("student successfully updated !");
        } else {
            System.out.println("student not found by enter name");
        }
    }

    void delete() {
        System.out.print("Enter student name to delete: ");
        String name=sc.nextLine();

        Student st = studentRepo.findByName(name)
                .orElse(null);

        if (st != null) {
            studentRepo.delete(st);
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found by Entered name !");
        }
    }

    void getOneStudnet() {
        System.out.println("enter name you want to show: ");
        String name = sc.nextLine();

        Student st = studentRepo.findByName(name)
                .orElse(null);
        if (st != null) {
            System.out.println("studnet :" + st.toString());
        } else {
            System.out.println("student is not found");
        }
    }

    void getAllStudnet() {
        List<Student> students = studentRepo.findAll();
        for (Student st : students) {
            System.out.println("Studnet list: " + st.toString());
        }
    }
}