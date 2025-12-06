package com.erp.service;

import com.erp.entity.Customer;
import com.erp.entity.Order;
import com.erp.entity.Product;
import com.erp.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OrderService {
    
    @Autowired
    private OrderRepository orderRepository;
    
    @Autowired
    private ProductService productService;
    
    @Autowired
    private CustomerService customerService;
    
    @Transactional
    public Order createOrder(Order order) {
        // Validate customer exists
        Customer customer = customerService.getCustomerById(order.getCustomer().getId());
        order.setCustomer(customer);
        
        // Validate product exists and has sufficient stock
        Product product = productService.getProductById(order.getProduct().getId());
        
        if (product.getQuantity() < order.getQuantity()) {
            throw new RuntimeException("Insufficient stock for product: " + product.getName() + 
                    ". Available: " + product.getQuantity() + ", Required: " + order.getQuantity());
        }
        
        order.setProduct(product);
        
        // Calculate total amount
        double totalAmount = product.getPrice() * order.getQuantity();
        order.setTotalAmount(totalAmount);
        
        // Set default status
        if (order.getStatus() == null) {
            order.setStatus(Order.OrderStatus.PENDING);
        }
        
        // Reduce product stock
        productService.updateStock(product.getId(), -order.getQuantity());
        
        return orderRepository.save(order);
    }
    
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
    
    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
    }
    
    public List<Order> getOrdersByCustomer(Long customerId) {
        return orderRepository.findByCustomerId(customerId);
    }
    
    public List<Order> getOrdersByStatus(Order.OrderStatus status) {
        return orderRepository.findByStatus(status);
    }
    
    @Transactional
    public Order updateOrderStatus(Long id, Order.OrderStatus status) {
        Order order = getOrderById(id);
        
        // If cancelling order, restore stock
        if (status == Order.OrderStatus.CANCELLED && order.getStatus() != Order.OrderStatus.CANCELLED) {
            productService.updateStock(order.getProduct().getId(), order.getQuantity());
        }
        
        order.setStatus(status);
        return orderRepository.save(order);
    }
    
    public void deleteOrder(Long id) {
        if (!orderRepository.existsById(id)) {
            throw new RuntimeException("Order not found with id: " + id);
        }
        orderRepository.deleteById(id);
    }
}
