
package com.cdac.product.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.cdac.product.dao.ProductDAO;
import com.cdac.product.model.Product;

@Controller
public class ProductController {

    @Autowired
    private ProductDAO dao;

    // Display Login Page
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // Display Registration Form
    @GetMapping("/")
    public String home() {
        return "index";
    }

    // Insert Product
    @PostMapping("/save")
    public String saveProduct(Product p, Model model) {

        dao.insertProduct(p);

        model.addAttribute("msg",
                "Product Registered Successfully!");

        return "success";
    }

    // View All Products
    @GetMapping("/view")
    public String viewProducts(Model model) {

        List<Product> products = dao.getAllProducts();

        model.addAttribute("products", products);

        return "view";
    }
    

    // Search Products
    @GetMapping("/search")
    public String searchProducts(
            @RequestParam("keyword") String keyword,
            Model model) {

        List<Product> products = dao.searchProducts(keyword);

        model.addAttribute("products", products);
        model.addAttribute("keyword", keyword);

        return "view";
    }


    // Display Edit Form
    @GetMapping("/edit/{pid}")
    public String editProduct(@PathVariable int pid,
                              Model model) {

        Product p = dao.getProductById(pid);

        if (p == null) {
            return "redirect:/view";
        }

        model.addAttribute("product", p);

        return "edit";
    }

    // Update Product
    @PostMapping("/update")
    public String updateProduct(Product p, Model model) {

        dao.updateProduct(p);

        model.addAttribute("msg",
                "Product Updated Successfully!");

        return "success";
    }

    // Delete Product
    @PostMapping("/delete/{pid}")
    public String deleteProduct(@PathVariable int pid) {

        dao.deleteProduct(pid);

        return "redirect:/view";
    }

}
