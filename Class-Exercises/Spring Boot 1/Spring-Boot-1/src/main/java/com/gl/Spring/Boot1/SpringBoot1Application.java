package com.gl.Spring.Boot1;

import java.util.ArrayList;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.gl.Spring.Boot1.Models.Student;
import com.gl.Spring.Boot1.Repos.StudentRepository;

@SpringBootApplication
public class SpringBoot1Application {

    public static void main(String[] args) {
        SpringApplication.run(SpringBoot1Application.class, args);
            System.out.println("vamsi");
    }

//    // Use CommandLineRunner to run code after context starts
//    @Bean
//    public CommandLineRunner demo(StudentRepository stdrepo) {
//        return args -> {
//
//            List<Student> students = new ArrayList<>();
//            students.add(new Student("vamsi", 34));
//            students.add(new Student("kiran", 32));
//            students.add(new Student("chandu", 69));
//
//            stdrepo.saveAll(students);
//
//            System.out.println("Students saved successfully!");
//        };
//    }
}
