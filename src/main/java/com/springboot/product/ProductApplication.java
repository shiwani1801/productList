package com.springboot.product;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

//swagger  //http://localhost:8080/swagger-ui/index.html
@OpenAPIDefinition(
		info = @Info(
				title = "Product Service Rest Api Documentation",
				description = "Product Service Rest Api",
				version = "v1",
				contact = @Contact(
						name = "Shiwani",
						email = "Shiwa@gmail.com"
				)
		),externalDocs = @ExternalDocumentation(
		description = "sharepoint URL Product Service Api",
		url = "https://example.com"
)
)
@SpringBootApplication
public class ProductApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProductApplication.class, args);
	}

}
