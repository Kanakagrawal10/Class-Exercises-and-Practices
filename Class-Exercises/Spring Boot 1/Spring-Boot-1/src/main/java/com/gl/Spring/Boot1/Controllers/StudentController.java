package com.gl.Spring.Boot1.Controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.gl.Spring.Boot1.Models.Student;
import com.gl.Spring.Boot1.Services.StudentService;

@RestController
@RequestMapping("/api")
public class StudentController {
	
	
	StudentService service;
	
	public StudentController(StudentService service) {
		this.service=service;
	}
	

	@PostMapping("/addstudent")
	public ResponseEntity<Student> addStudent(@RequestBody Student student){
	   return ResponseEntity.ok(service.addStudent(student));
	}
	
	
	@GetMapping("/getallstudents")
	public ResponseEntity<List<Student>> getAllStudents(){
		return ResponseEntity.ok(service.getAllStudents());
	}
	
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteStudent(@PathVariable int id) {
		service.deleteStudent(id);
		return ResponseEntity.ok().body("deleted student successfully");
	}
	
	@GetMapping("/findstudent/{id}")
	public Optional<Student> findStudentById(@PathVariable int id){
		return service.findStudent(id);
	}
	@GetMapping("/findstudent/name/{name}")
	public List<Student> findStudentByName(@PathVariable String name) {
	    return service.findStudentByName(name);
	}

	
}
