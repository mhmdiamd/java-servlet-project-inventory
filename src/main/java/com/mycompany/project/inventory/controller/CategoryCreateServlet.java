package com.mycompany.project.inventory.controller;

import com.mycompany.project.inventory.dao.CategoryDAO;
import com.mycompany.project.inventory.model.Category;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

/**
 * Category Create Servlet
 * Handles creation of new categories
 */
@WebServlet(name = "CategoryCreateServlet", urlPatterns = {"/categories/create"})
public class CategoryCreateServlet extends HttpServlet {
    
    private CategoryDAO categoryDAO;
    
    @Override
    public void init() throws ServletException {
        categoryDAO = new CategoryDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Forward to category form
        request.getRequestDispatcher("/categories/category-form.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            // Get parameters
            String name = request.getParameter("name");
            String description = request.getParameter("description");
            
            // Basic validation
            if (name == null || name.trim().isEmpty()) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Category name is required");
                return;
            }
            
            // Create category object
            Category category = new Category();
            category.setName(name.trim());
            category.setDescription(description != null ? description.trim() : "");
            
            // Save to database
            boolean success = categoryDAO.createCategory(category);
            
            if (success) {
                // Redirect to category list with success message
                response.sendRedirect(request.getContextPath() + "/categories?success=created");
            } else {
                // Creation failed
                response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Failed to create category");
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "An error occurred while creating the category");
        }
    }
}
