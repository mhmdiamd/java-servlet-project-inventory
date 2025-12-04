package com.mycompany.project.inventory.controller;

import com.mycompany.project.inventory.dao.ItemDAO;
import com.mycompany.project.inventory.model.Item;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

/**
 * Item Delete Servlet
 * Handles deletion of items
 */
@WebServlet(name = "ItemDeleteServlet", urlPatterns = {"/items/delete"})
public class ItemDeleteServlet extends HttpServlet {
    
    private ItemDAO itemDAO;
    
    @Override
    public void init() throws ServletException {
        itemDAO = new ItemDAO();
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idStr = request.getParameter("id");
        
        if (idStr == null || idStr.trim().isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Item ID is required");
            return;
        }
        
        try {
            int id = Integer.parseInt(idStr);
            
            // Check if item exists
            Item item = itemDAO.getItemById(id);
            if (item == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "Item not found");
                return;
            }
            
            // Delete item
            boolean success = itemDAO.deleteItem(id);
            
            if (success) {
                // Redirect to item list with success parameter
                response.sendRedirect(request.getContextPath() + "/items?success=deleted");
            } else {
                response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Failed to delete item");
            }
            
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid item ID format");
        }
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "GET method is not supported for delete operation");
    }
}
