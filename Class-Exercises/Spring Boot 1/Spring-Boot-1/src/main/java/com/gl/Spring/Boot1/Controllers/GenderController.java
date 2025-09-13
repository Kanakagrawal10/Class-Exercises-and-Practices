package com.gl.Spring.Boot1.Controllers;


import com.gl.Spring.Boot1.Models.*;
import com.gl.Spring.Boot1.Services.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/gender")
public class GenderController {

    @Autowired
    private GenderService genderService;

    @PostMapping("/add")//http://localhost:8081/gender/add
    public ResponseEntity<String> add(@RequestParam String name) {
        genderService.add(name);
        return ResponseEntity.status(HttpStatus.OK).body("Gender added");
    }
    
    @GetMapping("/getbyid")
    public  Gender getById(@RequestParam int id) {
    	return genderService.getById(id);
    }
    
    
    @GetMapping("/getall")   //http://localhost:8081/gender/getall
    public ResponseEntity<List<Gender>> getAll() {
        List<Gender> genders = genderService.getAll();
        return ResponseEntity.status(HttpStatus.OK).body(genders);
    }
}
