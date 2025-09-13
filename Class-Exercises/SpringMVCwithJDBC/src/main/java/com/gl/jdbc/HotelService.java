package com.gl.jdbc;

import java.sql.ResultSet;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.datasource.SimpleDriverDataSource;

public class HotelService {
	public boolean addHotel(String name, String address) {
		try {
			 
			 SimpleDriverDataSource dataSource = new SimpleDriverDataSource();
			 dataSource.setDriver(new com.mysql.cj.jdbc.Driver());
	            dataSource.setUrl("jdbc:mysql://localhost:3306/SPRING");
	            dataSource.setUsername("root");
	            dataSource.setPassword("Va@9059580476");
			 JdbcTemplate template = new JdbcTemplate(dataSource);
			 String insertSql = "insert into hotel (name, address) values(?,?)";
			 template.update(insertSql,name,address);
			 return true;
		 }catch(Exception e) {
			 System.out.println("Error in Spring JDBC :"+e.getMessage());
			 return false;
		 }
	}
	
	public List getAllHotels() {
		try {
			
			 SimpleDriverDataSource dataSource = new SimpleDriverDataSource();
			 dataSource.setDriver(new com.mysql.cj.jdbc.Driver());
	            dataSource.setUrl("jdbc:mysql://localhost:3306/SPRING");
	            dataSource.setUsername("root");
	            dataSource.setPassword("Va@9059580476");
			 JdbcTemplate template = new JdbcTemplate(dataSource);
			 String select = "select * from hotel";
			
			 List<Hotel> hotel = template.query(select, new RowMapper() {
					 
					 public Object mapRow(ResultSet rs, int rowNum) {
						 try {
							 Hotel temp = new Hotel();
							 temp.setId(rs.getInt("id"));
							 temp.setName(rs.getString("name"));
							 temp.setAddress(rs.getString("address"));
							
							 return temp;
						 }
						 catch(Exception ex ) {
							 System.out.println("error in RowMapper:"+ex.getMessage());
							 return null;
						 }
					 }
					 });
			 
			 return hotel;
			 
	}
		
		catch(Exception ex) {
		 System.out.println("error in RowMapper:"+ex.getMessage());
			 return null;
	}
		
		
		
		
		}
}
