package com.gl.Spring.Boot1.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;

import com.gl.Spring.Boot1.Models.Person;
import com.gl.Spring.Boot1.Models.PhoneNumber;
import com.gl.Spring.Boot1.Repos.PersonRepository;
import com.gl.Spring.Boot1.Repos.PhoneNumberRepository;

@Service
public class PhonenumbeService {
	
	@Autowired
	PhoneNumberRepository phonerepo;
	@Autowired
	PersonRepository personrepo;
	
	
	
    public PhoneNumber addNewNumber(String number,int  person_id) {
    	Person person= personrepo.findById(person_id).orElseThrow(()->new RuntimeException("person not found"));
    	PhoneNumber newContact= new PhoneNumber(number,person);
    	return phonerepo.save(newContact);
    }
    
    public List<PhoneNumber> getAllNumbers(){
    	return phonerepo.findAll();
    }
}
