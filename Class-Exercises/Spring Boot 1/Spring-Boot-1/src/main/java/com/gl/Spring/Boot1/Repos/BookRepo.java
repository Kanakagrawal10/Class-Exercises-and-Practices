package com.gl.Spring.Boot1.Repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gl.Spring.Boot1.Models.Book;

public interface BookRepo  extends JpaRepository<Book,Integer>{
	

}

