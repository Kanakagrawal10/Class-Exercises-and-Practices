package com.gl.Spring.Boot1.Controllers;

import com.gl.Spring.Boot1.Models.*;
import com.gl.Spring.Boot1.Services.BookService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/book")
public class BookController {
	
	@Autowired 
	BookService bookservice;
	
	@GetMapping("/getall")
	public List<Book> getAll(){
		return bookservice.getAll();
		
	}
	
	@PostMapping("/add")
	
	public Book add(@RequestParam String name) {
		return bookservice.add(name);
	}

}
