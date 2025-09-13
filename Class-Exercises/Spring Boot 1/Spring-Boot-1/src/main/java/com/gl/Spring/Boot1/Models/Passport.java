package com.gl.Spring.Boot1.Models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Passport {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private int id;
   private String number;
   
   
   @OneToOne
   @JoinColumn(name = "person_id")
   private Person person;
   
   public Passport() {}
   
   public Passport(String number,Person person) {
	   this.number=number;
	   this.person=person;
   }

   public int getId() {
	return id;
   }

   public void setId(int id) {
	this.id = id;
   }

   public String getNumber() {
	return number;
   }

   public void setNumber(String number) {
	this.number = number;
   }

   public Person getPerson() {
	return person;
   }

   public void setPerson(Person person) {
	this.person = person;
   }
   
   
   
   
}
