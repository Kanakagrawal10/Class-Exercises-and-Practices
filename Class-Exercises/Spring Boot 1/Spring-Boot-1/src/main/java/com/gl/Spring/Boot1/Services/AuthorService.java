package com.gl.Spring.Boot1.Services;

import com.gl.Spring.Boot1.Models.Author;
import com.gl.Spring.Boot1.Models.Book;
import com.gl.Spring.Boot1.Repos.AuthorRepo;
import com.gl.Spring.Boot1.Repos.BookRepo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthorService  {

   @Autowired
   AuthorRepo authorrepo;
   @Autowired
   BookRepo bookrepo;
	
	public Author add(String name) {
		Author a= new Author(name);
		return authorrepo.save(a);
	}
	
    public List<Author> getAll(){
    	return authorrepo.findAll();
    }
    
    public Author assignBook(int author_id,int book_id) {
    	Author author= authorrepo.findById(author_id).orElseThrow(()->new RuntimeException("Author not found"));
    	Book book= bookrepo.findById(book_id).orElseThrow(()->new RuntimeException("Book not found"));
    	
    	author.getBooks().add(book);
    	return authorrepo.save(author);
    }

}
