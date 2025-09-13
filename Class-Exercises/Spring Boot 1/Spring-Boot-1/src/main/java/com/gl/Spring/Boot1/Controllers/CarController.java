package com.gl.Spring.Boot1.Controllers;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.gl.Spring.Boot1.Models.Car;
import com.gl.Spring.Boot1.Services.CarService;

@RestController
@RequestMapping("/api")
public class CarController {

    private final CarService service;

    public CarController(CarService service) {
        this.service = service;
    }

    //Get all cars
    @GetMapping("/getallcars")
    public ResponseEntity<List<Car>> getAllCars() {
        return ResponseEntity.ok(service.getAllCars());
    }

    //Add car
    @PostMapping("/addcar")
    public ResponseEntity<Car> addCar(@RequestBody Car car) {
        return ResponseEntity.ok(service.addCar(car));
    }

    //Get car by ID
    @GetMapping("/car")
    public ResponseEntity<Car> getCarById(@RequestParam int id) {
        return service.getCarById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    //Update car
    @PutMapping("/updatecar/{id}")
    public ResponseEntity<Car> updateCar(@PathVariable int id, @RequestBody Car car) {
    	car.setModel(234);
    	car.setName("KIA@");
        return ResponseEntity.ok(service.updateCar(id, car));
    }

    //Delete car
    @DeleteMapping("/deletecar/{id}")
    public ResponseEntity<Void> deleteCar(@PathVariable int id) {
        service.deleteCar(id);
        return ResponseEntity.noContent().build();
    }
}
