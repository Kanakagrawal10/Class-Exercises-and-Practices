package com.example.demo.pojo;

import lombok.Data;

@Data
public class SearchProductApiData {
	private String searchText;

	public String getSearchText() {
		return searchText;
	}
	

}
