package com.mycompany.project.inventory.controller;

import com.mycompany.project.inventory.dao.CategoryDAO;
import com.mycompany.project.inventory.dao.ItemDAO;
import com.mycompany.project.inventory.model.Category;
import com.mycompany.project.inventory.model.Item;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

/**
 * Item Edit Servlet
 * Handles updating existing inventory items
 */
@WebServlet(name = "ItemEditServlet", urlPatterns = {"/items/edit"})
public class ItemEditServlet extends HttpServlet {
    
    private ItemDAO itemDAO;
    private CategoryDAO categoryDAO;
    
    @Override
    public void init() throws ServletException {
        itemDAO = new ItemDAO();
        categoryDAO = new CategoryDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idStr = request.getParameter("id");
        
        if (idStr == null || idStr.trim().isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Item ID is required");
            return;
        }
        
        try {
            int id = Integer.parseInt(idStr);
            Item item = itemDAO.getItemById(id);
            
            if (item == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "Item not found");
                return;
            }
            
            // Set item as request attribute
            request.setAttribute("item", item);
            
            // Fetch categories for dropdown
            List<Category> categories = categoryDAO.getAllCategories();
            request.setAttribute("categories", categories);
            
            // Forward to item form
            request.getRequestDispatcher("/items/item-form.jsp").forward(request, response);
            
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid Item ID");
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            // Get parameters
            String idStr = request.getParameter("id");
            String itemName = request.getParameter("itemName");
            String categoryIdStr = request.getParameter("categoryId");
            String quantityStr = request.getParameter("quantity");
            String unitPriceStr = request.getParameter("unitPrice");
            String description = request.getParameter("description");
            
            // Basic validation
            if (idStr == null || idStr.trim().isEmpty() ||
                itemName == null || itemName.trim().isEmpty() ||
                categoryIdStr == null || categoryIdStr.trim().isEmpty() ||
                quantityStr == null || quantityStr.trim().isEmpty() ||
                unitPriceStr == null || unitPriceStr.trim().isEmpty()) {
                
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "All fields are required");
                return;
            }
            
            // Parse numeric values
            int id = Integer.parseInt(idStr);
            int categoryId = Integer.parseInt(categoryIdStr);
            int quantity = Integer.parseInt(quantityStr);
            BigDecimal unitPrice = new BigDecimal(unitPriceStr);
            
            // Get existing item to preserve code and created_at
            Item existingItem = itemDAO.getItemById(id);
            if (existingItem == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "Item not found");
                return;
            }
            
            // Update fields
            existingItem.setItemName(itemName);
            existingItem.setCategoryId(categoryId);
            existingItem.setQuantity(quantity);
            existingItem.setUnitPrice(unitPrice);
            existingItem.setDescription(description);
            
            // Validate item
            if (!existingItem.isValid()) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, existingItem.getValidationError());
                return;
            }
            
            // Save to database
            boolean success = itemDAO.updateItem(existingItem);
            
            if (success) {
                // Redirect to item list with success message
                response.sendRedirect(request.getContextPath() + "/items?success=updated");
            } else {
                // Update failed
                response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Failed to update item");
            }
            
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid number format");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "An unexpected error occurred");
        }
    }
}
