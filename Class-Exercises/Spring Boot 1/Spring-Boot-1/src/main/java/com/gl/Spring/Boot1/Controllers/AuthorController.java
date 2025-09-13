package com.gl.Spring.Boot1.Controllers;

import com.gl.Spring.Boot1.Models.Author;
import com.gl.Spring.Boot1.Services.AuthorService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("author")
public class AuthorController {

	@Autowired
	AuthorService authorService;
	
	
	@GetMapping("/getall")
	public List<Author> getAll(){
		return authorService.getAll();
	}
	
	@PostMapping("/add")
	public Author add(@RequestParam String name) {
		return authorService.add(name);
	}
	
	@PostMapping("/mapbook")
	public ResponseEntity<String> mapBook(@RequestParam int author_id,@RequestParam int book_id){
		Author author= authorService.assignBook(author_id, book_id);
		if(author==null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("error in mapping course");
		}
		return ResponseEntity.status(HttpStatus.OK).body("mapped successfully");
	}

}
