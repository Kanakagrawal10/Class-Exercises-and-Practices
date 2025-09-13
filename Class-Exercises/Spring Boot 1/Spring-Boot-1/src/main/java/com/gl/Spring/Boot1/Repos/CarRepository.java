package com.gl.Spring.Boot1.Repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gl.Spring.Boot1.Models.Car;

public interface CarRepository extends JpaRepository<Car,Integer> {
	
	
	

}
