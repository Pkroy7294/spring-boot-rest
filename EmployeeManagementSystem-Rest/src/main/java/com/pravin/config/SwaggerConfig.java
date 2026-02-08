package com.pravin.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class SwaggerConfig {

	@Bean
	public OpenAPI employeeOpenAPI() {
		return new OpenAPI().info(new Info().title("Employee Management System API")
				.description("REST APIs for managing employees").version("1.0"));
	}
}
