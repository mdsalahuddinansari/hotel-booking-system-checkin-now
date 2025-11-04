package com.microservice3;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "MICROSERVICE-1", url = "http://localhost:8081")
public interface Client {
	@GetMapping("/message")
	public String getData();

}
