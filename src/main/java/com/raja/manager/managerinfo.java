package com.raja.manager;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
public class managerinfo	
{
	@Bean
	public DriverManagerDataSource deo()
	{
		DriverManagerDataSource dr=new DriverManagerDataSource();
		dr.setDriverClassName("com.mysql.cj.jdbc.Driver");
		dr.setUrl("jdbc:mysql://localhost:3306/manager");
		dr.setUsername("root");
		dr.setPassword("Narayan@123");
		return dr;
	}
	
	@Bean
	public JdbcTemplate jdc()
	{
		return new JdbcTemplate(deo());
	}
}
