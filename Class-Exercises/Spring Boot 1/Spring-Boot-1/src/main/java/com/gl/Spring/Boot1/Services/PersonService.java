package com.gl.Spring.Boot1.Services;

import com.gl.Spring.Boot1.Models.*;
import com.gl.Spring.Boot1.Repos.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonService {

    @Autowired
    private PersonRepository personRepo;

    @Autowired
    private GenderRepository genderRepo;

    public Person add(String name, int genderId) {
        Gender gender = genderRepo.findById(genderId)
                .orElseThrow(() -> new RuntimeException("Gender not found"));
        Person person = new Person(name, gender);
        return personRepo.save(person);
    }

    public List<Person> getAll() {
        return personRepo.findAll();
    }
    
    public Person getById(int id) {
    	Person p= personRepo.findById(id).orElseThrow(()->new RuntimeException("Person not found with ID"+id));
    	return p;
    }

    
    public Person updatePerson(String name,int person_id,int gender_id) {
    	
    	Gender gender= genderRepo.findById(gender_id).orElseThrow(()->new RuntimeException("No gender found"));
    	Person person= personRepo.findById(person_id).orElseThrow(()->new RuntimeException("No person found"));
    	
    	person.setName(name);
    	person.setGender(gender);
    	
        return personRepo.save(person);
    }
    
    public List<Person> filterByGender(int id){
    	
    	Gender gender= genderRepo.findById(id).orElseThrow(()->new RuntimeException("gender not found"));
    	return personRepo.findByGender(gender);
    	
    	
    }
    public List<Person> filterByName(String name){
    	
    	
    	return personRepo.findByName(name);
    	
    	
    }
    
    
    
}


