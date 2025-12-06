package com.smarterp.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Product Entity - Represents inventory items
 * 
 * This entity stores product information including name, category,
 * price, and stock quantity.
 * 
 * Used in the Inventory Management module.
 */
@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    /**
     * Primary Key - Auto-generated product ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Product name
     */
    @Column(nullable = false, length = 150)
    private String name;

    /**
     * Product category
     * Example: Electronics, Furniture, Stationery
     */
    @Column(nullable = false, length = 100)
    private String category;

    /**
     * Product unit price
     * 
     * Uses BigDecimal for precise monetary calculations
     */
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    /**
     * Current stock quantity
     * 
     * If stockQuantity < 10, system shows "Low Stock" warning
     */
    @Column(nullable = false)
    private Integer stockQuantity;

    /**
     * Product record creation timestamp
     */
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    /**
     * Product record last update timestamp
     */
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    /**
     * Helper method to check if product is low on stock
     * 
     * @return true if stock is below 10 units
     */
    @Transient // Not stored in database, calculated on-the-fly
    public boolean isLowStock() {
        return this.stockQuantity != null && this.stockQuantity < 10;
    }

    /**
     * Set timestamps automatically before saving new product
     */
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Update timestamp automatically before updating product
     */
    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
