package org.spring.simplewebapp.controller;


import org.spring.simplewebapp.models.Product;
import org.spring.simplewebapp.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
public class ProductController {

    @Autowired
    ProductService productService;

//    @GetMapping("/products")
//    public List<Product> getAllProducts(){
//        return productService.getProductList();
//    }
    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts(){
        return new ResponseEntity<>(productService.getProductList(), HttpStatus.OK);
    }

//    @GetMapping("/products/{prodId}")
//    public Product getProductById(@PathVariable int prodId){
//        return productService.getProductById(prodId);
//    }

    @GetMapping("/products/{prodId}")
    public ResponseEntity<?> getProductById(@PathVariable int prodId){
        Product product = productService.getProductById(prodId);
        if(product != null){
        return new ResponseEntity<>(product, HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>("Product with given id not found!!",HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/products/add")
    public ResponseEntity<?> addProduct(@RequestBody Product product){
        if(productService.getProductById(product.getProdId())!=null){
            return new ResponseEntity<>("Product with giver Id is already exist!",HttpStatus.CONFLICT);
        }
        else if (productService.addProduct(product)){
            return new ResponseEntity<>(HttpStatus.CREATED);
        }
        else {
            return new ResponseEntity<>("Product not added, error!!!",HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/products/addAll")
    public boolean addAllProduct(@RequestBody List<Product> product){
        return productService.addAllProduct(product);
    }

//    @DeleteMapping("/products/deleteProduct/{prodId}")
//    public boolean deleteProduct(@PathVariable int prodId){
//        return productService.deleteProduct(prodId);
//    }
    @DeleteMapping("/products/deleteProduct/{prodId}")
    public boolean deleteProduct(@PathVariable int prodId){
        return productService.deleteProduct(prodId);
    }

}
