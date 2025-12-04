package com.mycompany.project.inventory.controller;

import com.mycompany.project.inventory.dao.ItemDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

/**
 * Dashboard Servlet
 * Displays main dashboard with statistics
 */
@WebServlet(name = "DashboardServlet", urlPatterns = {"/dashboard"})
public class DashboardServlet extends HttpServlet {
    
    private ItemDAO itemDAO;
    
    @Override
    public void init() throws ServletException {
        itemDAO = new ItemDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Get statistics
        int totalItems = itemDAO.getTotalItemCount();
        int lowStockItems = itemDAO.getLowStockItemCount();
        
        // Set attributes for JSP
        request.setAttribute("totalItems", totalItems);
        request.setAttribute("lowStockItems", lowStockItems);
        
        // Forward to dashboard JSP
        request.getRequestDispatcher("/dashboard.jsp").forward(request, response);
    }
}
