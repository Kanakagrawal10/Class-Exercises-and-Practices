package com.gl.Spring.Boot1.Services;

import com.gl.Spring.Boot1.Models.*;
import com.gl.Spring.Boot1.Repos.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GenderService {

    @Autowired
    private GenderRepository genderRepo;

    public Gender add(String name) {
        Gender gender = new Gender(name);
        return genderRepo.save(gender);
    }

    public List<Gender> getAll() {
        return genderRepo.findAll();
    }
    
    public Gender getById(int id) {
    	Gender g= genderRepo.findById(id).orElseThrow(()->new RuntimeException("No gender found"));
       return g;
    }
}
