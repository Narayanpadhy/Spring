package com.raja.manager;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

public class test {

	public static void main(String[] args)
	{
		AnnotationConfigApplicationContext ac= new AnnotationConfigApplicationContext(managerinfo.class);
		JdbcTemplate template = ac.getBean(JdbcTemplate.class);
		String query="insert into mng values(3,'nonac',3000)";
		int update = template.update(query);
		if(update > 0)
		{
			System.out.println("update sccessfully");
		}
		else
		System.err.println("not updayted");
	}

}
