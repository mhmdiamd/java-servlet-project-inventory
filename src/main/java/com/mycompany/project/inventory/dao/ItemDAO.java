package com.mycompany.project.inventory.dao;

import com.mycompany.project.inventory.model.Item;
import com.mycompany.project.inventory.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Item Data Access Object
 * Handles all CRUD operations for Item entity
 */
public class ItemDAO {
    
    /**
     * Get all items
     * @return List of all items
     */
    public List<Item> getAllItems() {
        List<Item> items = new ArrayList<>();
        String sql = "SELECT i.*, c.name as category_name FROM items i JOIN categories c ON i.category_id = c.id ORDER BY i.created_at DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                items.add(extractItemFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting all items");
            e.printStackTrace();
        }
        
        return items;
    }
    
    /**
     * Get item by ID
     * @param id Item ID
     * @return Item object if found, null otherwise
     */
    public Item getItemById(int id) {
        String sql = "SELECT i.*, c.name as category_name FROM items i JOIN categories c ON i.category_id = c.id WHERE i.id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return extractItemFromResultSet(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error getting item by ID: " + id);
            e.printStackTrace();
        }
        
        return null;
    }
    
    /**
     * Create new item
     * @param item Item object
     * @return true if successful, false otherwise
     */
    public boolean createItem(Item item) {
        String sql = "INSERT INTO items (item_code, item_name, category_id, quantity, unit_price, description) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, item.getItemCode());
            pstmt.setString(2, item.getItemName());
            pstmt.setInt(3, item.getCategoryId());
            pstmt.setInt(4, item.getQuantity());
            pstmt.setBigDecimal(5, item.getUnitPrice());
            pstmt.setString(6, item.getDescription());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error creating item: " + item.getItemCode());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Update existing item
     * @param item Item object
     * @return true if successful, false otherwise
     */
    public boolean updateItem(Item item) {
        String sql = "UPDATE items SET item_name = ?, category_id = ?, quantity = ?, unit_price = ?, description = ? WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, item.getItemName());
            pstmt.setInt(2, item.getCategoryId());
            pstmt.setInt(3, item.getQuantity());
            pstmt.setBigDecimal(4, item.getUnitPrice());
            pstmt.setString(5, item.getDescription());
            pstmt.setInt(6, item.getId());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error updating item: " + item.getId());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Delete item
     * @param id Item ID
     * @return true if successful, false otherwise
     */
    public boolean deleteItem(int id) {
        String sql = "DELETE FROM items WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting item: " + id);
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Search items by name or code
     * @param query Search query
     * @return List of matching items
     */
    public List<Item> searchItems(String query) {
        List<Item> items = new ArrayList<>();
        String sql = "SELECT i.*, c.name as category_name FROM items i JOIN categories c ON i.category_id = c.id WHERE i.item_name LIKE ? OR i.item_code LIKE ? ORDER BY i.created_at DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            String searchPattern = "%" + query + "%";
            pstmt.setString(1, searchPattern);
            pstmt.setString(2, searchPattern);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    items.add(extractItemFromResultSet(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error searching items: " + query);
            e.printStackTrace();
        }
        
        return items;
    }

    /**
     * Get items by category ID
     * @param categoryId Category ID
     * @return List of items in the category
     */
    public List<Item> getItemsByCategoryId(int categoryId) {
        List<Item> items = new ArrayList<>();
        String sql = "SELECT i.*, c.name as category_name FROM items i JOIN categories c ON i.category_id = c.id WHERE i.category_id = ? ORDER BY i.created_at DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, categoryId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    items.add(extractItemFromResultSet(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error getting items by category: " + categoryId);
            e.printStackTrace();
        }
        
        return items;
    }

    /**
     * Get total item count
     * @return Total number of items
     */
    public int getTotalItemCount() {
        String sql = "SELECT COUNT(*) FROM items";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    /**
     * Get count of items with low stock (< 20)
     * @return Number of low stock items
     */
    public int getLowStockItemCount() {
        String sql = "SELECT COUNT(*) FROM items WHERE quantity < 20";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
    
    /**
     * Helper method to extract Item from ResultSet
     */
    private Item extractItemFromResultSet(ResultSet rs) throws SQLException {
        Item item = new Item();
        item.setId(rs.getInt("id"));
        item.setItemCode(rs.getString("item_code"));
        item.setItemName(rs.getString("item_name"));
        item.setCategoryId(rs.getInt("category_id"));
        item.setCategoryName(rs.getString("category_name"));
        item.setQuantity(rs.getInt("quantity"));
        item.setUnitPrice(rs.getBigDecimal("unit_price"));
        item.setDescription(rs.getString("description"));
        
        Timestamp createdAt = rs.getTimestamp("created_at");
        if (createdAt != null) {
            item.setCreatedAt(createdAt.toLocalDateTime());
        }
        
        Timestamp updatedAt = rs.getTimestamp("updated_at");
        if (updatedAt != null) {
            item.setUpdatedAt(updatedAt.toLocalDateTime());
        }
        
        return item;
    }
}
