package com.example.demo.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.pojo.SearchProductApiData;

@RestController
public class CarController {
	
	@PostMapping("/api/searchword")
	public String SearchProducts(@RequestBody SearchProductApiData apiData) {
		System.out.println(apiData.getSearchText());
		return apiData.getSearchText();
	}
	
	

}
