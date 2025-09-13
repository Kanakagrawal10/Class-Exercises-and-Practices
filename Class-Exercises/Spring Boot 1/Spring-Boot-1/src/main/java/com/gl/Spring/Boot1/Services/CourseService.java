package com.gl.Spring.Boot1.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gl.Spring.Boot1.Models.Course;
import com.gl.Spring.Boot1.Repos.CourseRepo;

@Service
public class CourseService {
	
	@Autowired
	CourseRepo courserepo;
    
	public Course addCourse(String name, double fee, int duration) {
		
		Course c= new Course(name,fee,duration);
		return courserepo.save(c);
	}
	 
}
