package com.test.spring.demos.repo;

import java.util.List;


import org.springframework.data.repository.CrudRepository;


import com.test.spring.demos.model.Product;

public interface ProductRepos extends CrudRepository<Product, Long> {

	
	List<Product> findByName(String name);
}
