package com.example.Product_Manager.service;

import com.example.Product_Manager.data.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class ProductService {

    private List<Product> list = new ArrayList<>();

    public ProductService() {
        Product product = new Product();
        product.setProductId(UUID.randomUUID().toString());
        product.setName("Demo Product");
        product.setDescription("Demo product description");
        product.setPrice(4500.45);

        list.add(product);
    }
    public Product add(Product product){
        product.setProductId(UUID.randomUUID().toString());
        list.add(product);
        return product;
    }


    public List<Product> getAll(){
        return list;
    }


    public void delete(String id){
        list.removeIf(product -> product.getProductId().equals(id));
    }
}