package com.gl.Spring.Boot1.Models;

import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;

@Entity
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private double fee;
    private int duration;

    
    @JsonIgnore
    @ManyToMany(mappedBy = "courses") // non-owning side
    private Set<Student1> students;

    public Course() {}

    public Course(String name, double fee, int duration) {
        this.name = name;
        this.fee = fee;
        this.duration = duration;
    }

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getFee() {
		return fee;
	}

	public void setFee(double fee) {
		this.fee = fee;
	}

	public int getDuration() {
		return duration;
	}

	public void setDuration(int duration) {
		this.duration = duration;
	}

	public Set<Student1> getStudents() {
		return students;
	}

	public void setStudents(Set<Student1> students) {
		this.students = students;
	}

    // getters & setters
    
}
