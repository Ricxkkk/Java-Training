package com.coforge.training.springcore.model;

/**
*Author  :Rishabh.Porwal
*Date    :Sep 26, 2025
*Time    :4:44:06 PM
*Project :spring-core
*
*Bean class for DI using Annotation Config 
*for annotation config , we don't need any XML file
*/

public class Airline {

	private String name;
	private int code;
	private String country;
	
	public Airline(String name, int code, String country) {
		super();
		this.name = name;
		this.code = code;
		this.country = country;
	}
	public void display() {
		System.out.println(this.name+" "+this.code+" "+this.country);
	}
	
}
