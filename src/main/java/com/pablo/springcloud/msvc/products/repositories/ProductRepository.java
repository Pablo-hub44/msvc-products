package com.pablo.springcloud.msvc.products.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pablo.libs.msvc.commons.entities.Product;

//import com.pablo.springcloud.msvc.products.entities.Product;
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

}
