package com.test.spring.demos.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.test.spring.demos.model.Product;
import com.test.spring.demos.repo.ProductRepos;

@Service
@Transactional
public class ServiceImplProduct {

	
	//@Autowired
	private final ProductRepos prodRepos;
	
	public ServiceImplProduct(ProductRepos prodRepos) {
		this.prodRepos = prodRepos;
	}
	
	
	public Product save(Product product) {
		return prodRepos.save(product);
	}
	
	public Iterable<Product>findAll(){
		return prodRepos.findAll();
	}
	
	public List<Product>findByName(String name){
		return prodRepos.findByName(name);
		
	}
	
}
