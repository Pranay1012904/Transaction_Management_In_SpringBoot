package com.transaction.demo_one.controller;

import com.transaction.demo_one.entity.Product;
import com.transaction.demo_one.service.InventoryService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/product/api")
@AllArgsConstructor
public class ProductController {
    private InventoryService inventoryService;

    @PostMapping("/create")
    public ResponseEntity<Product> createProduct(@RequestBody Product product){
          Product savedProduct= inventoryService.updateProductProductDetails(product);
          return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
    }
}
