package com.mycompany.project.inventory.controller;

import com.mycompany.project.inventory.dao.CategoryDAO;
import com.mycompany.project.inventory.model.Category;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

/**
 * Category List Servlet
 * Handles listing of categories
 */
@WebServlet(name = "CategoryListServlet", urlPatterns = {"/categories", "/categories/"})
public class CategoryListServlet extends HttpServlet {
    
    private CategoryDAO categoryDAO;
    
    @Override
    public void init() throws ServletException {
        categoryDAO = new CategoryDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Fetch all categories
        List<Category> categories = categoryDAO.getAllCategories();
        
        // Set categories as request attribute
        request.setAttribute("categories", categories);
        
        // Forward to category list JSP
        request.getRequestDispatcher("/categories/category-list.jsp").forward(request, response);
    }
}
