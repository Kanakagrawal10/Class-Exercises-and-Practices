package com.gl.Spring.Boot1.Services;
import com.gl.Spring.Boot1.Repos.CourseRepo;
import com.gl.Spring.Boot1.Repos.Student1Repo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gl.Spring.Boot1.Models.Course;
import com.gl.Spring.Boot1.Models.Student1;

@Service
public class Student1Service {
	
	@Autowired
	Student1Repo student1Repo;
	
	@Autowired
	CourseRepo courseRepo;

    
	public Student1 addStudent(String name , int age) {
		Student1 s= new Student1(name,age);
		return student1Repo.save(s);
	}


	public Student1 assignCourse(int studentId, int courseId) {
	    Student1 student = student1Repo.findById(studentId)
	            .orElseThrow(() -> new RuntimeException("Student not found with id: " + studentId));

	    Course course = courseRepo.findById(courseId)
	            .orElseThrow(() -> new RuntimeException("Course not found with id: " + courseId));

	    // map course to student
	    student.getCourses().add(course);

	    return student1Repo.save(student);
	}


	public List<Student1> getAll() {
		
		return student1Repo.findAll();
	}

	

}
