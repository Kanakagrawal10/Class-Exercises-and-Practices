package com.gl.Spring.Boot1.Repos;

import org.springframework.data.jpa.repository.JpaRepository;
import com.gl.Spring.Boot1.Models.Student1;
import java.util.List;

public interface Student1Repo extends JpaRepository<Student1, Integer>{
	public List<Student1> findByAgeGreaterThan(int age);
	

}
