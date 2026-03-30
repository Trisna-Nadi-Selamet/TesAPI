package com.test.spring.demos.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.test.spring.demos.model.Product;
import com.test.spring.demos.service.ServiceImplProduct;

@RestController
@RequestMapping("/api")
public class ControllerApi {

	private final ServiceImplProduct service;
	
	public ControllerApi(ServiceImplProduct service) {
		this.service = service;
	}
	
	@PostMapping("/product")
	public ResponseEntity<Product>create(@RequestBody Product product){
		return ResponseEntity.ok(service.save(product));
		
	}
	
	@GetMapping("/product")
	public Iterable<Product>findAll(){
		return service.findAll();
	}
	
	
	@GetMapping("/search")
	public List<Product> findBynameProd(@RequestBody Product product){
	    return service.findByName(product.getName());
	}
}
