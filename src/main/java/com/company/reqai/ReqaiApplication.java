package com.company.reqai;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ReqaiApplication {

	public static void main(String[] args) {
		SpringApplication.run(ReqaiApplication.class, args);
	}

	// Uygulama ayağa kalktığı anda terminale bu mesajı basar
	@Bean
	public CommandLineRunner printSwaggerUrl() {
		return args -> {
			System.out.println("\n----------------------------------------------------------");
			System.out.println("\t🚀 SISTEM BASARIYLA CALISTI!");
			System.out.println("\t👉 Swagger Test Ekrani: http://localhost:8080/swagger-ui/index.html");
			System.out.println("----------------------------------------------------------\n");
		};
	}
}