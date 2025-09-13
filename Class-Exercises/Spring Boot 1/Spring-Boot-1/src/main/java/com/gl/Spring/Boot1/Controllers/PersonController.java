package com.gl.Spring.Boot1.Controllers;



import com.gl.Spring.Boot1.Services.*;
import com.gl.Spring.Boot1.Models.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/person")
public class PersonController {

    @Autowired
    private PersonService personService;

    @PostMapping("/add")
    public ResponseEntity<String> add(@RequestParam String name, @RequestParam int genderId) {
        personService.add(name, genderId);
        return ResponseEntity.status(HttpStatus.OK).body("Person added");
    }

    @GetMapping("/getall")
    public ResponseEntity<List<Person>> getAll() {
        List<Person> persons = personService.getAll();
        return ResponseEntity.status(HttpStatus.OK).body(persons);
    }
    
    @GetMapping("/getbyid")
    public Person getById(@RequestParam int id) {
    	return personService.getById(id);
    }
    
    @PutMapping("/updateperson")
    public Person updatePerson(@RequestParam String name,@RequestParam int person_id,@RequestParam int gender_id) {
    	return personService.updatePerson(name,person_id,gender_id);
    }
    
    @GetMapping("/filterbygender")
    public List<Person> filterByGender(@RequestParam int id){
    	return personService.filterByGender(id);
    }
    @GetMapping("/filterbyname")
    public List<Person> filterByName(@RequestParam String name){
    	return personService.filterByName(name);
    }
    
}

