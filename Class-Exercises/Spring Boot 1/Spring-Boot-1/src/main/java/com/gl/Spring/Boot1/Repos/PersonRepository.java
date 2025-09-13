package com.gl.Spring.Boot1.Repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gl.Spring.Boot1.Models.Gender;
import com.gl.Spring.Boot1.Models.Person;

public interface PersonRepository extends JpaRepository<Person, Integer>{
	
   List<Person> findByGender(Gender gender);

   List<Person> findByName(String name);
  
}
