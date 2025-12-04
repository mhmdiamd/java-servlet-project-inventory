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
 * Item Create Servlet
 * Handles creation of new inventory items
 */
@WebServlet(name = "ItemCreateServlet", urlPatterns = {"/items/create"})
public class ItemCreateServlet extends HttpServlet {
    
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
        
        // Fetch categories for dropdown
        List<Category> categories = categoryDAO.getAllCategories();
        request.setAttribute("categories", categories);
        
        // Forward to item form
        request.getRequestDispatcher("/items/item-form.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            // Get parameters
            String itemCode = request.getParameter("itemCode");
            String itemName = request.getParameter("itemName");
            String categoryIdStr = request.getParameter("categoryId");
            String quantityStr = request.getParameter("quantity");
            String unitPriceStr = request.getParameter("unitPrice");
            String description = request.getParameter("description");
            
            // Basic validation
            if (itemCode == null || itemCode.trim().isEmpty() ||
                itemName == null || itemName.trim().isEmpty() ||
                categoryIdStr == null || categoryIdStr.trim().isEmpty() ||
                quantityStr == null || quantityStr.trim().isEmpty() ||
                unitPriceStr == null || unitPriceStr.trim().isEmpty()) {
                
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "All fields are required");
                return;
            }
            
            // Parse numeric values
            int categoryId = Integer.parseInt(categoryIdStr);
            int quantity = Integer.parseInt(quantityStr);
            BigDecimal unitPrice = new BigDecimal(unitPriceStr);
            
            // Create item object
            Item item = new Item(itemCode, itemName, categoryId, quantity, unitPrice, description);
            
            // Validate item
            if (!item.isValid()) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, item.getValidationError());
                return;
            }
            
            // Save to database
            boolean success = itemDAO.createItem(item);
            
            if (success) {
                // Redirect to item list with success message
                response.sendRedirect(request.getContextPath() + "/items?success=created");
            } else {
                // Creation failed.
                response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Failed to create item");
            }
            
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid number format");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "An unexpected error occurred");
        }
    }
}
