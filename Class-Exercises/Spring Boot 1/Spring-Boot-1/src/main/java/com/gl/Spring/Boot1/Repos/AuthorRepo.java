package com.gl.Spring.Boot1.Repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gl.Spring.Boot1.Models.Author;


public interface AuthorRepo  extends JpaRepository<Author,Integer>{
	
}
