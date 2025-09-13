package com.gl.Spring.Boot1.Models;

import jakarta.persistence.*;
import lombok.Data;


@Entity
@Table(name = "car")  // matches your existing table
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto-increment id
    private Integer id;

    private Integer model;

    private String name;

    private Double price;  // changed to Double

    private Integer capacity;

    // Getters and setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getModel() { return model; }
    public void setModel(Integer model) { this.model = model; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }
}
