package com.erp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DashboardStats {
    private Long totalProducts;
    private Long totalCustomers;
    private Long totalEmployees;
    private Long totalOrders;
    private Long pendingOrders;
    private Long lowStockProducts;
    private Double totalRevenue;
}
