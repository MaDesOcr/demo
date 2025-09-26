package com.example.demo.controller;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.websocket.server.PathParam;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class HelloController {

	@GetMapping("/")
	public String hello() {
		return("Bonjour");
	}
	
	@GetMapping("/hello+")
	public String helloplus(){
		return("Bonjour+");
	}
	
	/*@PostMapping("/hello/{name}")
	public String helloWithParam(@PathVariable String name) {
		return "Hello : " + name;
	}*/
	@PostMapping("/hello")
	public String helloWithParam(@RequestParam String name) {
		return "Hello : " + name;
	}
	
	
	
	
}
