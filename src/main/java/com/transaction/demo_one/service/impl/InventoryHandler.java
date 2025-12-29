package com.transaction.demo_one.service.impl;

import com.transaction.demo_one.entity.Product;
import com.transaction.demo_one.repository.ProductRepository;
import com.transaction.demo_one.service.InventoryService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class InventoryHandler implements InventoryService{
    ProductRepository productRepository;
    @Override
    public Product updateProductProductDetails(Product product) {
       return productRepository.save(product);
    }

    @Override
    public Product getProduct(int id) {
       Product fetchedProduct= productRepository.findById(id).orElseThrow(()->new RuntimeException(String.format("Product with ID %d not Found!",id)));
        return fetchedProduct;
    }
}
