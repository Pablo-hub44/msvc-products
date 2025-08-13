package com.pablo.springcloud.msvc.products.controllers;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pablo.libs.msvc.commons.entities.Product;
//import com.pablo.springcloud.msvc.products.entities.Product;
import com.pablo.springcloud.msvc.products.services.ProductService;
import lombok.extern.log4j.Log4j2;
import org.springframework.web.bind.annotation.PutMapping;

@Log4j2
@RestController // controlador para peticiones http
@RequestMapping("/v1/products")
public class ProductController {

	private final ProductService productService;

	public ProductController(ProductService productService) {
		this.productService = productService;
	}

	@GetMapping("/")
	public ResponseEntity<List<Product>> listAll() {
		return new ResponseEntity<>(this.productService.findAll(), HttpStatus.OK);
	}

	@GetMapping("/{id}")
	public ResponseEntity<Product> findbyId(@PathVariable Long id) throws InterruptedException {
		if (id.equals(10L)) {
			throw new IllegalStateException("Producto no encontrado");// mandamos error, es para probar
		}
		if (id.equals(70L)) {
			TimeUnit.SECONDS.sleep(3L); // 3 segundos,llamada lenta, mandara error
		}
//		Optional<Product> productOptional = this.productService.findById(id);
//		
//		if(productOptional.isPresent()) {
//			return ResponseEntity.ok(productOptional.orElseThrow());
//		}
//		return ResponseEntity.notFound().build();

		return this.productService.findById(id).map(product -> new ResponseEntity<>(product, HttpStatus.OK)) // Si el
																												// producto
																												// se
																												// encuentra,
																												// retorna
																												// OK
				.orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND)); // Si no se encuentra, retorna 404
	}

	@PostMapping("/")
	public ResponseEntity<Product> createProduct(@RequestBody Product product) {
		
			return ResponseEntity.status(HttpStatus.CREATED).body(productService.save(product));
		

	}

	@PutMapping("/{id}")
	public ResponseEntity<?> updateProduct(@PathVariable Long id, @RequestBody Product product) {
		Optional<Product> productOptional = productService.findById(id);
		if (productOptional.isPresent()) {
			Product productDb = productOptional.orElseThrow();//accedemoal objeto encontrado y le seteamos los nuvos datos del request
			
			productDb.setName(product.getName());
			productDb.setPrice(product.getPrice());
			productDb.setCreateAt(product.getCreateAt());
			return ResponseEntity.status(HttpStatus.CREATED).body(productService.save(productDb));
			
		}
		return ResponseEntity.notFound().build();//response 404
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteProduct(@PathVariable Long id) {

		Optional<Product> productOptional = productService.findById(id);
		if (productOptional.isPresent()) {
			this.productService.deleteById(id);
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.notFound().build();
	}

}
