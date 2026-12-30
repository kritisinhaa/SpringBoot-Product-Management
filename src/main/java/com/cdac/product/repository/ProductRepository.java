package com.cdac.product.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cdac.product.model.Product;
import java.util.List;

public interface ProductRepository
        extends JpaRepository<Product, Integer> {
	 // Search Product by Name
    List<Product> findByPnameContainingIgnoreCase(String pname);

}
