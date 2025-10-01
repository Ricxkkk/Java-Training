package com.coforge.training.springcore;

import org.springframework.stereotype.Component;

import com.coforge.training.springcore.model.Airline;

/**
*Author  :Rishabh.Porwal
*Date    :Sep 26, 2025
*Time    :4:51:50 PM
*Project :spring-core
*
*Service class to provide Airline object with some hardcoded values 
   for demonstration purpose
*/

@Component
public class AirlineService {
	
	public Airline getSampleAirline() {
		return new Airline("AirIndia",101,"India");
	}

	public Airline getSampleAirline1() {
		return new Airline("Indigo",102,"USA");
	}

}
