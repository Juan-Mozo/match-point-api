package com.juanimozo.match_point_api;

import javax.sql.DataSource;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import lombok.extern.java.Log;

import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;

@SpringBootApplication
@Log
public class MatchPointApiApplication implements CommandLineRunner {

	private final DataSource dataSource;

	public MatchPointApiApplication(final DataSource dataSource) {
		this.dataSource = dataSource;
	}

	public static void main(String[] args) {
		SpringApplication.run(MatchPointApiApplication.class, args);
	}


	@Override
	public void run(String... args) {
		log.info("DataSource = " + dataSource.toString());
		final JdbcTemplate restTemplate = new JdbcTemplate(dataSource);
		restTemplate.execute("SELECT 1");
	}
}
