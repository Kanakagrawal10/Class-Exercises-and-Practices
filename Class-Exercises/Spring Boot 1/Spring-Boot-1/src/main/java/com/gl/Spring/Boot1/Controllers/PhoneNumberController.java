package com.gl.Spring.Boot1.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.gl.Spring.Boot1.Models.PhoneNumber;
import com.gl.Spring.Boot1.Services.PhonenumbeService;

@RestController
@RequestMapping("/phone")
@CrossOrigin(origins = "http://localhost:3000")
public class PhoneNumberController {

	@Autowired 
	PhonenumbeService phoneservice;
	
//	http://localhost:8081/phone/addnewnumber?number=9010127574&person_id=7
	@PostMapping("/addnewnumber")
	public PhoneNumber addNewNumber(@RequestParam String number, @RequestParam int person_id) {
		return phoneservice.addNewNumber(number, person_id);
	}
	
//	http://localhost:8081/phone/getallnumbers
	@GetMapping("/getallnumbers")
	public List<PhoneNumber> getAll(){
		return phoneservice.getAllNumbers();
	}
}
