package com.mycompany.project.inventory.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Item Model Class
 * Represents an inventory item in the system
 */
public class Item implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private Integer id;
    private String itemCode;
    private String itemName;
    private Integer categoryId;
    private String categoryName; // For display purposes
    private Integer quantity;
    private BigDecimal unitPrice;
    private String description;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    // Constructors
    public Item() {
    }
    
    public Item(String itemCode, String itemName, Integer categoryId, Integer quantity, BigDecimal unitPrice, String description) {
        this.itemCode = itemCode;
        this.itemName = itemName;
        this.categoryId = categoryId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.description = description;
    }
    
    public Item(Integer id, String itemCode, String itemName, Integer categoryId, 
                BigDecimal unitPrice, String description, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.itemCode = itemCode;
        this.itemName = itemName;
        this.categoryId = categoryId;
        this.unitPrice = unitPrice;
        this.description = description;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }
    
    // Getters and Setters
    public Integer getId() {
        return id;
    }
    
    public void setId(Integer id) {
        this.id = id;
    }
    
    public String getItemCode() {
        return itemCode;
    }
    
    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }
    
    public String getItemName() {
        return itemName;
    }
    
    public void setItemName(String itemName) {
        this.itemName = itemName;
    }
    
    public Integer getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Integer categoryId) {
        this.categoryId = categoryId;
    }
    
    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }
    
    public Integer getQuantity() {
        return quantity;
    }
    
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
    
    public BigDecimal getUnitPrice() {
        return unitPrice;
    }
    
    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    // Validation methods
    public boolean isValid() {
        return itemCode != null && !itemCode.trim().isEmpty() &&
               itemName != null && !itemName.trim().isEmpty() &&
               categoryId != null && categoryId > 0 &&
               quantity != null && quantity >= 0 &&
               unitPrice != null && unitPrice.compareTo(BigDecimal.ZERO) >= 0;
    }
    
    public String getValidationError() {
        if (itemCode == null || itemCode.trim().isEmpty()) {
            return "Item code is required";
        }
        if (itemName == null || itemName.trim().isEmpty()) {
            return "Item name is required";
        }
        if (categoryId == null || categoryId <= 0) {
            return "Category is required";
        }
        if (quantity == null || quantity < 0) {
            return "Quantity must be a non-negative number";
        }
        if (unitPrice == null || unitPrice.compareTo(BigDecimal.ZERO) < 0) {
            return "Unit price must be a non-negative number";
        }
        return null;
    }
    
    @Override
    public String toString() {
        return "Item{" +
                "id=" + id +
                ", itemCode='" + itemCode + '\'' +
                ", itemName='" + itemName + '\'' +
                ", categoryId=" + categoryId +
                ", categoryName='" + categoryName + '\'' +
                ", quantity=" + quantity +
                ", unitPrice=" + unitPrice +
                ", description='" + description + '\'' +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}
