package com.project.userinfo;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

@SpringBootApplication
public class UserInformationApplication {

	@Autowired
	private DataSource dataSource;

	public static void main(String[] args) {
		SpringApplication.run(UserInformationApplication.class, args);
	}

	@PostConstruct
	public void init() {
		try (Connection conn = dataSource.getConnection()) {
			System.out.println("Database connection successful: " + conn.getCatalog());
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}