package com.pablo.springcloud.msvc.products.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pablo.libs.msvc.commons.entities.Product;

//import com.pablo.springcloud.msvc.products.entities.Product;

@Service
public class ProductService {

	@Autowired
	private ProductDAOImpl productDaoImpl;
	
	
	public List<Product> findAll() {
		return this.productDaoImpl.findAll();
	}
	
	public Optional<Product> findById(Long id) {
		return this.productDaoImpl.findById(id);
	}
	
	public Product save(Product product) {
		return this.productDaoImpl.save(product);
	}
	    
	   public void deleteById(Long id) {
		   this.productDaoImpl.deleteById(id);
	   }
}
