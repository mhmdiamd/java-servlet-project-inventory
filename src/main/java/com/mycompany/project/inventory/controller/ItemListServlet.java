package com.mycompany.project.inventory.controller;

import com.mycompany.project.inventory.dao.ItemDAO;
import com.mycompany.project.inventory.model.Item;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

/**
 * Item List Servlet
 * Displays list of all items
 */
@WebServlet(name = "ItemListServlet", urlPatterns = {"/items"})
public class ItemListServlet extends HttpServlet {
    
    private ItemDAO itemDAO;
    private com.mycompany.project.inventory.dao.CategoryDAO categoryDAO;
    
    @Override
    public void init() throws ServletException {
        itemDAO = new ItemDAO();
        categoryDAO = new com.mycompany.project.inventory.dao.CategoryDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String searchQuery = request.getParameter("search");
        String categoryIdStr = request.getParameter("category");
        List<Item> items;
        
        if (searchQuery != null && !searchQuery.trim().isEmpty()) {
            items = itemDAO.searchItems(searchQuery.trim());
            request.setAttribute("searchQuery", searchQuery);
        } else if (categoryIdStr != null && !categoryIdStr.trim().isEmpty()) {
            try {
                int categoryId = Integer.parseInt(categoryIdStr);
                items = itemDAO.getItemsByCategoryId(categoryId);
                request.setAttribute("selectedCategoryId", categoryId);
            } catch (NumberFormatException e) {
                items = itemDAO.getAllItems();
            }
        } else {
            items = itemDAO.getAllItems();
        }
        
        // Fetch categories for filter dropdown
        request.setAttribute("categories", categoryDAO.getAllCategories());
        request.setAttribute("items", items);
        request.getRequestDispatcher("/items/item-list.jsp").forward(request, response);
    }
}
