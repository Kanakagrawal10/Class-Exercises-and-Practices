package com.gl.Spring.Boot1.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gl.Spring.Boot1.Models.Book;
import com.gl.Spring.Boot1.Repos.BookRepo;

@Service
public class BookService {
	
	@Autowired
	BookRepo bookrepo;
   
	public Book add(String name) {
		Book b= new Book(name);
		return bookrepo.save(b);
		
	}
	
	public List<Book> getAll(){
		return bookrepo.findAll();
	}
	
}
