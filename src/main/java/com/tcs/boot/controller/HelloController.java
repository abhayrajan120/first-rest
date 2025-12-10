package com.tcs.boot.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/rest/service")
public class HelloController {
	
	@GetMapping("/test")
	public String confirm() {
		return "connected";
	}
	
	
	
}
