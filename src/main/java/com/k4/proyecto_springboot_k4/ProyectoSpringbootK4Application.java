package com.k4.proyecto_springboot_k4;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ProyectoSpringbootK4Application {

	public static void main(String[] args) {
		SpringApplication.run(ProyectoSpringbootK4Application.class, args);
	}

}
	@Configuration
	public static class MyConfiguration{
		@Bean
		public WebMvcConfigurer corsConfigurer(){
			return new WebMvcConfigurer() {
				@Override
				public void addCorsMappings(CorsRegistry registry) {
					registry.addMapping("/**")
							.allowedHeaders("HEAD", "GET", "POST", "DELETE", "PATCH");
				}
			};
		}
	}