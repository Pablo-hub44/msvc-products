package com.pablo.springcloud.msvc.products.services;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pablo.libs.msvc.commons.entities.Product;
//import com.pablo.springcloud.msvc.products.entities.Product;
import com.pablo.springcloud.msvc.products.repositories.ProductRepository;



@Service
public class ProductDAOImpl implements IProductDAO{
	
	//final tipo de dato inmutable conseguido en proceso de compilacion
	private final ProductRepository productRepository;
	
	//componente de spring para configuraciones de spring
	private final Environment environment;
	
	//definir el constructor para definir su valor  pk es final
	public ProductDAOImpl(ProductRepository productRepository, Environment environment) {
		this.productRepository = productRepository;
		this.environment = environment;
	}

	@Override
	@Transactional(readOnly=true) // para sincronizar los datos de laDB con los datos de la aplicacin
	public List<Product> findAll() {
		return (List<Product>)productRepository.findAll().stream().map(product->{
			product.setPort(Integer.parseInt(environment.getProperty("local.server.port")));
			return product;
			//con stream procesamos la lista para mapear cada elemento a como queramos
		}).collect(Collectors.toList()); 
	}
	//

	@Override
	@Transactional(readOnly=true)
	public Optional<Product> findById(Long id) {
		return this.productRepository.findById(id).map(product ->{
			product.setPort(Integer.parseInt(environment.getProperty("local.server.port")));
			return product;
		});
	}

	@Override
	@Transactional
	public Product save(Product product) {
		return this.productRepository.save(product);
	}

	@Override
	public void deleteById(Long id) {
		 this.productRepository.deleteById(id);
	}

}
