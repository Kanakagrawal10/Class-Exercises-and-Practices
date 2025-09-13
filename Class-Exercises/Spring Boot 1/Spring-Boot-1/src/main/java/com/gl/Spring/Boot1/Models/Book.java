package com.gl.Spring.Boot1.Models;
import jakarta.persistence.*;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

 
    @JsonIgnore
    @ManyToMany(mappedBy = "books") 
    private Set<Author> authors;
    

    public Book() {	}
    public Book(String name) {
    	this.name = name;
    }
	// getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Set<Author> getAuthors() { return authors; }
    public void setAuthors(Set<Author> authors) { this.authors = authors; }
}
