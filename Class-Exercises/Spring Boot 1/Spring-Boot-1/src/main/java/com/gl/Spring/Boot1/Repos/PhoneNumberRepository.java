package com.gl.Spring.Boot1.Repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gl.Spring.Boot1.Models.Person;
import com.gl.Spring.Boot1.Models.PhoneNumber;

public interface PhoneNumberRepository extends JpaRepository<PhoneNumber, Integer> {


	

}
