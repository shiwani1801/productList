package com.springboot.productList;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ProductListApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProductListApplication.class, args);

	}

//In this Spring Boot REST API tutorial, you 'll learn how to handle relationships between entities using JPA.
//Specifically, we'll explore the Product-Category relationship,
// where a Product belongs to a Category, and a Category can have multiple Products. This tutorial will guide you through creating
// and managing these relationships in a real-world Spring Boot application.
//We'll cover everything from setting up your project to implementing the API endpoints, and we'll ensure you're equipped to handle one-to-many and many-to-one relationships in your future projects.
//
//What you'll learn:
//
//Setting up a Spring Boot project with JPA.
//Defining entity relationships (one-to-many and many-to-one).
//Creating and returning DTOs to prevent infinite loops.
//Building REST API endpoints to manage and retrieve Product and Category data.
//Whether you're a beginner or an experienced developer, this tutorial will help you understand how to create a robust and scalable REST API with Spring Boot.
}
