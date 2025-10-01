package com.coforge.training.springcore.model;

/**
*Author  :Rishabh.Porwal
*Date    :Sep 27, 2025
*Time    :10:21:34 AM
*Project :spring-core
*/

public class Product {

	private String name;
	private double price;
	/**
	 * @param name the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}
	/**
	 * @param price the price to set
	 */
	public void setPrice(double price) {
		this.price = price;
	}
	
	//toString() is equivalent to display()
	@Override
	public String toString() {
		return "Product [name=" + name + ", price=" + price + "]";
	}
	
	
}
