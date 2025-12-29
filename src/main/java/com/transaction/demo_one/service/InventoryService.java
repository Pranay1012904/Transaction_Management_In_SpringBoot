package com.transaction.demo_one.service;

import com.transaction.demo_one.entity.Product;

public interface InventoryService {

    Product updateProductProductDetails(Product product);
    Product getProduct(int id);
}
