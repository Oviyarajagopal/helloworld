
package com.grocery.controller;

import com.grocery.model.Order;
import com.grocery.model.OrderStatus;
import com.grocery.service.CustomerService;
import com.grocery.service.OrderService;
import com.grocery.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/orders")
public class OrderController {
    
    @Autowired
    private OrderService orderService;
    
    @Autowired
    private CustomerService customerService;
    
    @Autowired
    private ProductService productService;
    
    @GetMapping
    public String listOrders(Model model) {
        model.addAttribute("orders", orderService.getAllOrders());
        return "orders/list";
    }
    
    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("order", new Order());
        model.addAttribute("customers", customerService.getAllCustomers());
        model.addAttribute("products", productService.getAllProducts());
        return "orders/create";
    }
    
    @PostMapping("/save")
    public String createOrder(@ModelAttribute Order order) {
        orderService.createOrder(order);
        return "redirect:/orders";
    }
    
    @GetMapping("/view/{id}")
    public String viewOrder(@PathVariable Long id, Model model) {
        Order order = orderService.getOrderById(id);
        model.addAttribute("order", order);
        return "orders/view";
    }
    
    @GetMapping("/update-status/{id}")
    public String showUpdateStatusForm(@PathVariable Long id, Model model) {
        Order order = orderService.getOrderById(id);
        model.addAttribute("order", order);
        model.addAttribute("statuses", OrderStatus.values());
        return "orders/update-status";
    }
    
    @PostMapping("/update-status/{id}")
    public String updateOrderStatus(@PathVariable Long id, @RequestParam OrderStatus status) {
        orderService.updateOrderStatus(id, status);
        return "redirect:/orders/view/" + id;
    }
    
    @GetMapping("/customer/{customerId}")
    public String getOrdersByCustomer(@PathVariable Long customerId, Model model) {
        model.addAttribute("orders", orderService.getOrdersByCustomerId(customerId));
        model.addAttribute("customer", customerService.getCustomerById(customerId));
        return "orders/list";
    }
}