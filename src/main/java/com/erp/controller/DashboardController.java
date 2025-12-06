package com.erp.controller;

import com.erp.dto.DashboardStats;
import com.erp.entity.Order;
import com.erp.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {
    
    @Autowired
    private ProductRepository productRepository;
    
    @Autowired
    private CustomerRepository customerRepository;
    
    @Autowired
    private EmployeeRepository employeeRepository;
    
    @Autowired
    private OrderRepository orderRepository;
    
    @GetMapping("/stats")
    public ResponseEntity<DashboardStats> getDashboardStats() {
        DashboardStats stats = new DashboardStats();
        
        stats.setTotalProducts(productRepository.count());
        stats.setTotalCustomers(customerRepository.count());
        stats.setTotalEmployees(employeeRepository.count());
        stats.setTotalOrders(orderRepository.count());
        
        stats.setPendingOrders(
            (long) orderRepository.findByStatus(Order.OrderStatus.PENDING).size()
        );
        
        stats.setLowStockProducts(
            (long) productRepository.findByQuantityLessThan(10).size()
        );
        
        // Calculate total revenue from all orders
        Double totalRevenue = orderRepository.findAll()
            .stream()
            .mapToDouble(Order::getTotalAmount)
            .sum();
        stats.setTotalRevenue(totalRevenue);
        
        return ResponseEntity.ok(stats);
    }
}
