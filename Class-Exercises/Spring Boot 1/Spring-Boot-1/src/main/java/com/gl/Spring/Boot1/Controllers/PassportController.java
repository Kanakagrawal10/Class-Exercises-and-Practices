package com.gl.Spring.Boot1.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.gl.Spring.Boot1.Models.Passport;
import com.gl.Spring.Boot1.Services.PassportService;

@RestController
@RequestMapping("/passport")
public class PassportController {
	
	@Autowired
	PassportService service;
	
	@PostMapping("/addpassport")
	public Passport addPassport(@RequestParam String number,@RequestParam int id) {
		
		return service.addPassport(number, id);
		
	}
	
	@GetMapping("/getallpassports")
	public List<Passport> getAllPassports(){
		return service.getAll();
	}
	
	@GetMapping("/getbyid")
	public Passport getById(@RequestParam int id) {
		return service.getById(id);
	}
	
	@PutMapping("/updatepassport")
	public Passport updatePassport(@RequestParam int passport_id,@RequestParam String number,@RequestParam int person_id) {
		
		return service.updatePassport(number,person_id ,passport_id );
		
	}
 
}
