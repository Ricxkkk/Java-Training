package com.coforge.training.helloworld.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
*Author  :Rishabh.Porwal
*Date    :Sep 29, 2025
*Time    :3:09:10 PM
*Project :hello-world
*/
@Controller
public class HelloWorldViewController {

	//Open Browser -- https://localhost:8082/myweb/rishabh
	@GetMapping("/rishabh")
	public String getMethodName(Model m) {
		m.addAttribute("name", "Rishabh Porwal");
		m.addAttribute("city", "Auraiya");
		m.addAttribute("country", "India");
		m.addAttribute("hello", "Hello from Spring Boot using JSP Views");
		
		return "welcome";   //welcome.jsp
	}
}
