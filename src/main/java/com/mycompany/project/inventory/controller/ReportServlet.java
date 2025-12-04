package com.mycompany.project.inventory.controller;

import com.mycompany.project.inventory.dao.ItemDAO;
import com.mycompany.project.inventory.model.Item;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Report Servlet
 * Generates JasperReports PDF reports
 */
@WebServlet(name = "ReportServlet", urlPatterns = {"/reports/items"})
public class ReportServlet extends HttpServlet {
    
    private ItemDAO itemDAO;
    
    @Override
    public void init() throws ServletException {
        itemDAO = new ItemDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            // Get all items from database
            List<Item> items = itemDAO.getAllItems();
            
            // Create data source from items list
            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(items);
            
            // Load report template
            InputStream reportStream = getServletContext().getResourceAsStream("/WEB-INF/reports/item_report.jrxml");
            
            if (reportStream == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "Report template not found");
                return;
            }
            
            // Compile report
            JasperReport jasperReport = JasperCompileManager.compileReport(reportStream);
            
            // Parameters for report
            Map<String, Object> parameters = new HashMap<>();
            parameters.put("ReportTitle", "Inventory Items Report");
            
            HttpSession session = request.getSession(false);
            String generatedBy = session != null ? (String) session.getAttribute("fullName") : "System";
            parameters.put("GeneratedBy", generatedBy);
            
            // Fill report with data
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, dataSource);
            
            // Export to PDF
            byte[] pdfBytes = JasperExportManager.exportReportToPdf(jasperPrint);
            
            // Set response headers for PDF download
            response.setContentType("application/pdf");
            response.setHeader("Content-Disposition", "attachment; filename=inventory_report.pdf");
            response.setContentLength(pdfBytes.length);
            
            // Write PDF to response
            response.getOutputStream().write(pdfBytes);
            response.getOutputStream().flush();
            
            System.out.println("Report generated successfully");
            
        } catch (JRException e) {
            System.err.println("Error generating report");
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error generating report: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Unexpected error generating report");
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Unexpected error generating report");
        }
    }
}
