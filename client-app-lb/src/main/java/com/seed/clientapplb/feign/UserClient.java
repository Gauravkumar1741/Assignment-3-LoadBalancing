package com.seed.clientapplb.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "USER-SERVICE-LB")
public interface UserClient {

	@GetMapping("/login")
	String login();
}