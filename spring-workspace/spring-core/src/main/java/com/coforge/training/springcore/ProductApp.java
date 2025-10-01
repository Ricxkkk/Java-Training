package com.coforge.training.springcore;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.coforge.training.springcore.model.Product;

/**
*Author  :Rishabh.Porwal
*Date    :Sep 27, 2025
*Time    :10:29:39 AM
*Project :spring-core
*/

public class ProductApp {

	public static void main(String[] args) {
	ApplicationContext context = new AnnotationConfigApplicationContext(ProductConfig.class);
	
	Product product1 = context.getBean("product1",Product.class);
	Product product2 = context.getBean("product2",Product.class);
	Product product3 = context.getBean("product3",Product.class);

	System.out.println("Product1: "+product1);  //toString()
	System.out.println("Product2: "+product2);
	System.out.println("Product3: "+product3);
	
	((AnnotationConfigApplicationContext) context).close();
	}

}
