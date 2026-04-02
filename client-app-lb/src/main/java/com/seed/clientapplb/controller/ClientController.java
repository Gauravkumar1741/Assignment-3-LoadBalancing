package com.seed.clientapplb.controller;

import com.seed.clientapplb.feign.UserClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ClientController {

	@Autowired
	private UserClient userClient;

	@GetMapping("/testLogin")
	public String testLogin() {
		return userClient.login();
	}
}