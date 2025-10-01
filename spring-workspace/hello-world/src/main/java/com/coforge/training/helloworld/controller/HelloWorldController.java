package com.coforge.training.helloworld.controller;

import org.springframework.web.bind.annotation.RestController;

import com.coforge.training.helloworld.model.Employee;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


/**
*Author  :Rishabh.Porwal
*Date    :Sep 29, 2025
*Time    :2:35:52 PM
*Project :hello-world
*/

@RestController
public class HelloWorldController {

	//Open Browser -- http://localhost:8080/myweb/
	@GetMapping("/")
	public String sayHello() {
		return "Hello World from Spring Boot! 😍😍😁😁";
	}
	
	//Open Browser -- http://localhost:8080/myweb/test
	@GetMapping("/test")
	public String getTest() {
		return "She Sells Sea Shells in the Sea.";
	}
	
	//Open browser --https://localhost:8082/myweb/employees
	@GetMapping("/employees")
	public List<Employee> getEmployee() {
		Employee e1=new Employee(101,"James","Gosling","james@sun.com");
		Employee e2=new Employee(102,"Rod","Jhonson","rod@spring.com");
		Employee e3=new Employee(103,"Gavin","King","king@sun.com");
		Employee e4=new Employee(104,"David","King","dvd@lord.com");
		
		List<Employee> empList= new ArrayList<>();
		
		empList.add(e1);
		empList.add(e2);
		empList.add(e3);
		
		return  empList;
	}
}
