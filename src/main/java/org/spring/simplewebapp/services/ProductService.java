package org.spring.simplewebapp.services;

import org.spring.simplewebapp.models.Product;
import org.spring.simplewebapp.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class ProductService {

    @Autowired
    ProductRepo productRepo;

    public List<Product> getProductList() {
        return productRepo.findAll();
    }
    public Product getProductById(int id){
        return productRepo.findById(id).orElse(null);
    }
    public boolean addProduct(Product product){
        productRepo.save(product);
        return true;
    }
    public boolean updateProduct(Product product){
        productRepo.save(product);
        return true;
    }
    public boolean deleteProduct(int id){
        productRepo.deleteById(id);
        return true;
    }

    public boolean addAllProduct(List<Product> product) {
        productRepo.saveAll(product);
        return true;
    }
}
