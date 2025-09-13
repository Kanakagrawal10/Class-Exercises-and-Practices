package com.gl.Spring.Boot1.Repos;

import org.springframework.data.jpa.repository.JpaRepository;
import com.gl.Spring.Boot1.Models.Gender;

public interface GenderRepository extends JpaRepository<Gender, Integer> {

}
