<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard - Inventory Management System</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
    <%@ include file="/includes/header.jsp" %>
    
    <div class="container mt-4">
        <div class="row">
            <div class="col-12">
                <h1 class="mb-4">Dashboard</h1>
                <p class="lead">Welcome back, <strong>${sessionScope.fullName}</strong>!</p>
            </div>
        </div>
        
        <div class="row g-4 mt-2">
            <!-- Total Items Card -->
            <div class="col-md-4">
                <div class="card border-0 shadow-sm h-100">
                    <div class="card-body">
                        <div class="d-flex align-items-center">
                            <div class="flex-shrink-0">
                                <div class="bg-primary bg-opacity-10 p-3 rounded">
                                    <i class="bi bi-box-seam text-primary fs-1"></i>
                                </div>
                            </div>
                            <div class="flex-grow-1 ms-3">
                                <h6 class="text-muted mb-1">Total Items</h6>
                                <h2 class="mb-0">${totalItems}</h2>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
            
            <!-- Low Stock Card -->
            <div class="col-md-4">
                <div class="card border-0 shadow-sm h-100">
                    <div class="card-body">
                        <div class="d-flex align-items-center">
                            <div class="flex-shrink-0">
                                <div class="bg-warning bg-opacity-10 p-3 rounded">
                                    <i class="bi bi-exclamation-triangle text-warning fs-1"></i>
                                </div>
                            </div>
                            <div class="flex-grow-1 ms-3">
                                <h6 class="text-muted mb-1">Low Stock Items</h6>
                                <h2 class="mb-0">${lowStockItems}</h2>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
            
            <!-- Quick Actions Card -->
            <div class="col-md-4">
                <div class="card border-0 shadow-sm h-100">
                    <div class="card-body">
                        <h6 class="card-title mb-3">Quick Actions</h6>
                        <div class="d-grid gap-2">
                            <a href="${pageContext.request.contextPath}/items/create" class="btn btn-primary">
                                <i class="bi bi-plus-circle me-2"></i>Add New Item
                            </a>
                            <a href="${pageContext.request.contextPath}/reports/items" class="btn btn-outline-secondary">
                                <i class="bi bi-file-pdf me-2"></i>Generate Report
                            </a>
                        </div>
                    </div>
                </div>
            </div>
        </div>
        
        <div class="row mt-4">
            <div class="col-12">
                <div class="card border-0 shadow-sm">
                    <div class="card-body">
                        <h5 class="card-title mb-3">Recent Activity</h5>
                        <p class="text-muted">
                            <i class="bi bi-info-circle me-2"></i>
                            You have <strong>${totalItems}</strong> items in your inventory.
                            <c:if test="${lowStockItems > 0}">
                                <span class="text-warning">
                                    <strong>${lowStockItems}</strong> items are running low on stock.
                                </span>
                            </c:if>
                        </p>
                        <a href="${pageContext.request.contextPath}/items" class="btn btn-primary">
                            View All Items <i class="bi bi-arrow-right ms-2"></i>
                        </a>
                    </div>
                </div>
            </div>
        </div>
    </div>
    
    <%@ include file="/includes/footer.jsp" %>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
