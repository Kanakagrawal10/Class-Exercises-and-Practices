package com.gl.Spring.Boot1.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.gl.Spring.Boot1.Models.Student;
import com.gl.Spring.Boot1.Repos.StudentRepository;

@Service

public class StudentService {
	@Autowired
	StudentRepository repo;
	
	
	public Student addStudent(Student student) {
		return repo.save(student);
		
	}
	
	public List<Student> getAllStudents(){
		return repo.findAll();
	}
	
	public void deleteStudent(int student_id) {
		if(repo.existsById(student_id)) {
			repo.deleteById(student_id);
		}
		else {
			throw new RuntimeException("Student not found");
		}
	}

	public Optional<Student> findStudent(int id) {
		return repo.findById(id);
	}
	
	public List<Student> findStudentByName(String name) {
	    return repo.findAllByName(name);  // directly calls repo
	}



}
