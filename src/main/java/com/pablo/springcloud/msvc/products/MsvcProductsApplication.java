package com.pablo.springcloud.msvc.products;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EntityScan({"com.pablo.libs.msvc.commons.entities","com.pablo.springcloud.msvc.products.entities"}) //como es externo a este proyecto le ponemos la ruta para que lo escanee bien, separado por , se pueden poner varios
public class MsvcProductsApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsvcProductsApplication.class, args);
	}

}
