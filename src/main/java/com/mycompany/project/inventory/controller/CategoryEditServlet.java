package com.mycompany.project.inventory.controller;

import com.mycompany.project.inventory.dao.CategoryDAO;
import com.mycompany.project.inventory.model.Category;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

/**
 * Category Edit Servlet
 * Handles updating existing categories
 */
@WebServlet(name = "CategoryEditServlet", urlPatterns = {"/categories/edit"})
public class CategoryEditServlet extends HttpServlet {
    
    private CategoryDAO categoryDAO;
    
    @Override
    public void init() throws ServletException {
        categoryDAO = new CategoryDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idStr = request.getParameter("id");
        
        if (idStr == null || idStr.trim().isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Category ID is required");
            return;
        }
        
        try {
            int id = Integer.parseInt(idStr);
            Category category = categoryDAO.getCategoryById(id);
            
            if (category == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "Category not found");
                return;
            }
            
            // Set category as request attribute
            request.setAttribute("category", category);
            
            // Forward to category form
            request.getRequestDispatcher("/categories/category-form.jsp").forward(request, response);
            
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid Category ID");
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            // Get parameters
            String idStr = request.getParameter("id");
            String name = request.getParameter("name");
            String description = request.getParameter("description");
            
            // Basic validation
            if (idStr == null || idStr.trim().isEmpty() ||
                name == null || name.trim().isEmpty()) {
                
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Category ID and Name are required");
                return;
            }
            
            int id = Integer.parseInt(idStr);
            
            // Get existing category
            Category category = categoryDAO.getCategoryById(id);
            if (category == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "Category not found");
                return;
            }
            
            // Update fields
            category.setName(name.trim());
            category.setDescription(description != null ? description.trim() : "");
            
            // Save to database
            boolean success = categoryDAO.updateCategory(category);
            
            if (success) {
                // Redirect to category list with success message
                response.sendRedirect(request.getContextPath() + "/categories?success=updated");
            } else {
                // Update failed
                response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Failed to update category");
            }
            
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid number format");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "An unexpected error occurred");
        }
    }
}
