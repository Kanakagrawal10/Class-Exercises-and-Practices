package com.gl.Spring.Boot1.Repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gl.Spring.Boot1.Models.Course;

public interface CourseRepo extends JpaRepository<Course, Integer>{

}
