package com.seed.userservicelb.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
public class UserController {

	@GetMapping("/login")
	public String login() {
		return "Handled by instance: " + UUID.randomUUID().toString();
	}
}