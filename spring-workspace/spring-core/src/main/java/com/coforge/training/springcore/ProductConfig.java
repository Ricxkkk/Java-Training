package com.coforge.training.springcore;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import com.coforge.training.springcore.model.Product;

/**
*Author  :Rishabh.Porwal
*Date    :Sep 27, 2025
*Time    :10:23:21 AM
*Project :spring-core
*/

@Configuration //Configuration of Bean Objects
@ComponentScan(basePackages = "com.coforge.training.springcore.model")
public class ProductConfig {
	
	@Bean //object
	public Product product1() {
        Product product = new Product();
        product.setName("Laptop");
        product.setPrice(1500.00);
        return product;
    }

	@Bean
	public Product product2() {
        Product product = new Product();
        product.setName("TV");
        product.setPrice(1000.00);
        return product;
    }
	
	@Bean
	public Product product3() {
        Product product = new Product();
        product.setName("Microwave");
        product.setPrice(1800.00);
        return product;
    }
}
