
package com.cdac.product.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.cdac.product.model.Product;
import com.cdac.product.repository.ProductRepository;

@Repository
public class ProductDAO {

    @Autowired
    private ProductRepository repository;

    // Insert Product
    public int insertProduct(Product p) {

        Product result = repository.save(p);

        if (result != null) {
            return 1;
        }

        return 0;
    }

    // View All Products
    public List<Product> getAllProducts() {

        return repository.findAll();
    }

    // Get Product By ID
    public Product getProductById(int pid) {

        return repository.findById(pid).orElse(null);
    }

    // Search Product by Name
    public List<Product> searchProducts(String pname) {

        return repository.findByPnameContainingIgnoreCase(pname);

    }


    // Update Product
    public int updateProduct(Product p) {

        if (repository.existsById(p.getPid())) {

            repository.save(p);

            return 1;
        }

        return 0;
    }

    // Delete Product
    public int deleteProduct(int pid) {

        if (repository.existsById(pid)) {

            repository.deleteById(pid);

            return 1;
        }

        return 0;
    }
}
