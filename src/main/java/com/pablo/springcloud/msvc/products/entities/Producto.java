package com.pablo.springcloud.msvc.products.entities;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "products")//ya no usamos este, sino el que estan en commons
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // pk y auto incremental
    private Long id;

    private String name;

    @Column(name = "price")
    private Double price;

    @Column(name = "create_at")
    private LocalDate createAt;
    
    private int port;

    // seters y getters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public LocalDate getCreateAt() {
        return createAt;
    }

    public void setCreateAt(LocalDate createAt) {
        this.createAt = createAt;
    }

	

}
