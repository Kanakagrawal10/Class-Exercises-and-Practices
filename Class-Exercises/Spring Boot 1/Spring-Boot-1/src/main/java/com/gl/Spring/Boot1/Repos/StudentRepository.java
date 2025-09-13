package com.gl.Spring.Boot1.Repos;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gl.Spring.Boot1.Models.Student;



public interface StudentRepository extends JpaRepository<Student, Integer> {
	
	List<Student> findAllByName(String name);

    
}

