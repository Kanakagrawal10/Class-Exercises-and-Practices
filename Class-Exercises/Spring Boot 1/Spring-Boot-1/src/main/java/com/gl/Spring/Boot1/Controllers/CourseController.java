package com.gl.Spring.Boot1.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.gl.Spring.Boot1.Models.Course;
import com.gl.Spring.Boot1.Services.CourseService;

@RestController
@RequestMapping("/course")
public class CourseController {
	
	@Autowired
	CourseService courseservice;
	
//	http://localhost:8081/course/addcourse
	@PostMapping("/addcourse")
	public ResponseEntity<String> addCourse(@RequestParam String name, @RequestParam double fee,@RequestParam int duration) {
		
		Course course= courseservice.addCourse(name, fee, duration);
		if(course!=null) {
			return ResponseEntity.status(HttpStatus.OK).body("course added");
			
			
		}
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("course not added");
	}
  
}
