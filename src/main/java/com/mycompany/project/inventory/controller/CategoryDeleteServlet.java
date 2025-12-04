package com.mycompany.project.inventory.controller;

import com.mycompany.project.inventory.dao.CategoryDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

/**
 * Category Delete Servlet
 * Handles deletion of categories
 */
@WebServlet(name = "CategoryDeleteServlet", urlPatterns = {"/categories/delete"})
public class CategoryDeleteServlet extends HttpServlet {
    
    private CategoryDAO categoryDAO;
    
    @Override
    public void init() throws ServletException {
        categoryDAO = new CategoryDAO();
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idStr = request.getParameter("id");
        
        if (idStr == null || idStr.trim().isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Category ID is required");
            return;
        }
        
        try {
            int id = Integer.parseInt(idStr);
            
            // Delete from database
            boolean success = categoryDAO.deleteCategory(id);
            
            if (success) {
                // Redirect to category list with success message
                response.sendRedirect(request.getContextPath() + "/categories?success=deleted");
            } else {
                // Deletion failed (likely due to foreign key constraint)
                response.sendError(HttpServletResponse.SC_CONFLICT, "Cannot delete category. It might be in use by items.");
            }
            
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid Category ID");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "An error occurred while deleting the category");
        }
    }
}
