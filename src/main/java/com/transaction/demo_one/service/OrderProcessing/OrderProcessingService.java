package com.transaction.demo_one.service.OrderProcessing;

import com.transaction.demo_one.entity.Orders;
import com.transaction.demo_one.entity.Product;
import com.transaction.demo_one.service.InventoryService;
import com.transaction.demo_one.service.OrderService;
import lombok.AllArgsConstructor;
import org.hibernate.query.Order;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class OrderProcessingService {

    private final OrderService orderService;
    private final InventoryService inventoryService;

    @Transactional(readOnly = false,propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
    public Orders placeOrder(Orders order) {
        //get product inventory
        Product product = inventoryService.getProduct(order.getProductId());
        //validate stock availability
        if(order.getQuantity()> product.getStockQuantity()){
            throw new RuntimeException("Insufficient Stock Available!");
        }
        //update stock in inventory
        updateStockInventory(order, product);
        //update total price in order entity as per quantity ordered
        Orders savedOrder = updateTotalPrice(order, product);

        return savedOrder;
    }

    private Orders updateTotalPrice(Orders order, Product product) {
        order.setTotalPrice(order.getQuantity()* product.getPrice());
        //save order
        if(product.getPrice()>2000){
            throw new RuntimeException("DB Creahed!!");
        }
        Orders savedOrder = orderService.saverOrder(order);
        return savedOrder;
    }

    private void updateStockInventory(Orders order, Product product) {
        product.setStockQuantity(product.getStockQuantity()- order.getQuantity());
        inventoryService.updateProductProductDetails(product);
    }
}
