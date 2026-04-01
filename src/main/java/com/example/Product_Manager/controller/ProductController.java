package com.example.Product_Manager.controller;

import com.example.Product_Manager.data.Product;
import com.example.Product_Manager.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    @Autowired
    private ProductService productService;


    @PostMapping
    public Product createProduct(@RequestBody Product product){
    return productService.add(product);

    }
    @GetMapping
    public List<Product> getAll(){
        return productService.getAll();
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable String id){
        productService.delete(id);
    }

}
