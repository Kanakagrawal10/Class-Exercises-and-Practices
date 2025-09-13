package com.gl.Spring.Boot1.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.gl.Spring.Boot1.Models.Student1;
import com.gl.Spring.Boot1.Repos.Student1Repo;
import com.gl.Spring.Boot1.Services.Student1Service;

@RestController
@RequestMapping("/student1")
public class Student1Controller {

    

	
	@Autowired
	Student1Service studentservice;
     @Autowired
     Student1Repo studentRepo;

   	
	
	//http://localhost:8081/student1/addstudent?name=chandu&age=20
	@PostMapping("/addstudent")
	public ResponseEntity<String> addStudent(@RequestParam String name,@RequestParam int age) {
        
		Student1 s= studentservice.addStudent(name, age);
		if(s==null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("error in adding student");
		}
		return ResponseEntity.status(HttpStatus.OK).body("student added successfully");
	}
	
	
//	http://localhost:8081/student1/mapcourse
	@PostMapping("/mapcourse")
	public ResponseEntity<String> mapCourseToStudent(@RequestParam int student_id,@RequestParam int course_id){
		Student1 std= studentservice.assignCourse(student_id, course_id);
		if(std==null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("error in mapping course");
		}
		return ResponseEntity.status(HttpStatus.OK).body("mapped successfully");
		
	}
	
//	http://localhost:8081/student1/getall
	@GetMapping("/getall")
	public List<Student1> getAll(){
		return studentservice.getAll();
	}
	
//	http://localhost:8081/student1/greaterthan
	@GetMapping("/greaterthan")
	public List<Student1> greaterThan(@RequestParam int age){
		return    studentRepo.findByAgeGreaterThan(age);
		 
		

		
	}

}
