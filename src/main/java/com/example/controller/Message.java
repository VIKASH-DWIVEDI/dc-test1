package com.example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Message {

	
	@GetMapping("/message")
	public String getMsg() {
		return " Hello India";
	}
}
