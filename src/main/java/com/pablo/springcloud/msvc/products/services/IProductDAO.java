package com.pablo.springcloud.msvc.products.services;

import java.util.List;
import java.util.Optional;

import com.pablo.libs.msvc.commons.entities.Product;

//import com.pablo.springcloud.msvc.products.entities.Product;

public interface IProductDAO {

    List<Product> findAll();

    Optional<Product> findById(Long id);
    
    Product save(Product product);
    
    void deleteById(Long id);
}
