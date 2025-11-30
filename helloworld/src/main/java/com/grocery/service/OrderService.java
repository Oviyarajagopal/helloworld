
package com.grocery.service;

import com.grocery.model.Order;
import com.grocery.model.OrderItem;
import com.grocery.model.OrderStatus;
import com.grocery.model.Product;
import com.grocery.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;

@Service
public class OrderService {
    
    @Autowired
    private OrderRepository orderRepository;
    
    @Autowired
    private ProductService productService;
    
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
    
    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
    }
    
    public Order createOrder(Order order) {
        // Calculate total amount
        BigDecimal total = BigDecimal.ZERO;
        
        for (OrderItem item : order.getOrderItems()) {
            Product product = productService.getProductById(item.getProduct().getId());
            
            // Set the current price from product
            item.setPrice(product.getPrice());
            
            // Link the item to the order
            item.setOrder(order);
            
            // Calculate subtotal for this item
            BigDecimal subtotal = item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity()));
            total = total.add(subtotal);
            
            // Update product stock
            product.setStock(product.getStock() - item.getQuantity());
            productService.saveProduct(product);
        }
        
        order.setTotalAmount(total);
        return orderRepository.save(order);
    }
    
    public Order updateOrderStatus(Long id, OrderStatus status) {
        Order order = getOrderById(id);
        order.setStatus(status);
        return orderRepository.save(order);
    }
    
    public List<Order> getOrdersByCustomerId(Long customerId) {
        return orderRepository.findByCustomerId(customerId);
    }
    
    public List<Order> getOrdersByStatus(OrderStatus status) {
        return orderRepository.findByStatus(status);
    }
    
    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }
}