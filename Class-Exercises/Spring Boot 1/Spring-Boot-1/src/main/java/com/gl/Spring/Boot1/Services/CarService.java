package com.gl.Spring.Boot1.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.gl.Spring.Boot1.Models.Car;
import com.gl.Spring.Boot1.Repos.CarRepository;

@Service
public class CarService {
	
	private final CarRepository repo;
	
	public CarService(CarRepository repo) {
		this.repo=repo;
	}
	
	
	//Add car
	public Car addCar(Car car) {
		return repo.save(car);
	}
	
	
	//getAllCars
	public List<Car> getAllCars(){
		return repo.findAll();
	}
	
	
	//get element by id
	public Optional<Car> getCarById(int Id) {
		return repo.findById(Id);
	}
	
	//delete car
	public void deleteCar(int id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
        } else {
            throw new RuntimeException("Car not found with id: " + id);
        }
    }
	
	
	//update car
	public Car updateCar(int id, Car newCar) {
	    if (repo.existsById(id)) {
	        return repo.findById(id).map(car -> {
	            car.setModel(newCar.getModel());
	            car.setName(newCar.getName());
	            car.setPrice(newCar.getPrice());
	            car.setCapacity(newCar.getCapacity());
	            return repo.save(car);   // ✅ save and return updated car
	        }).orElseThrow(() -> new RuntimeException("Car not found with id: " + id));
	    } else {
	        throw new RuntimeException("Car not found with id: " + id);
	    }
	}

	
	
	
	
	
	

}
