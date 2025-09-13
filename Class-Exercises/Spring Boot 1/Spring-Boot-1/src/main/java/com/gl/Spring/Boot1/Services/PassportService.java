package com.gl.Spring.Boot1.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import com.gl.Spring.Boot1.Models.Passport;
import com.gl.Spring.Boot1.Models.Person;
import com.gl.Spring.Boot1.Repos.PassportRepository;
import com.gl.Spring.Boot1.Repos.PersonRepository;

@Service
public class PassportService {
	
	@Autowired
	PassportRepository passportrepo;
	
	@Autowired
	PersonRepository personrepo;
	
	
	public Passport addPassport(String number,int id) {
		
		Person person= personrepo.findById(id).orElseThrow(()->new RuntimeException("person not found with id"+id));
		
	  Passport passport = new Passport(number ,person);
	 return  passportrepo.save(passport);	
	}
	
	public List<Passport> getAll(){
		return passportrepo.findAll();
		
	}
	
	public Passport getById(int id) {
		Passport  p= passportrepo.findById(id).orElseThrow(()->new RuntimeException("Passport not found with ID"+id));
		
		return p;	
	}
	
	
	public Passport updatePassport(String number,int personid,int passportid) {
		
		Passport passport= passportrepo.findById(passportid).orElseThrow(()->new RuntimeException("Passport not found"));
		
		passport.setNumber(number);
		
		
		Person person= personrepo.findById(personid).orElseThrow(()->new RuntimeException("Person not found"));
		passport.setPerson(person);
		
		return passportrepo.save(passport);
		
	}
	

}
