<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Items List - Inventory Management System</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
    <%@ include file="/includes/header.jsp" %>
    
    <div class="container-fluid px-4 mt-4">
        <div class="row mb-4 align-items-center">
            <div class="col-md-4">
                <h1>Inventory Items</h1>
                <p class="text-muted">Manage your inventory items</p>
            </div>
            <div class="col-md-4">
                <form action="${pageContext.request.contextPath}/items" method="GET" class="d-flex gap-2">
                    <div class="input-group">
                        <span class="input-group-text bg-white"><i class="bi bi-search"></i></span>
                        <input type="text" name="search" class="form-control" placeholder="Search items..." value="${searchQuery}">
                    </div>
                    <select name="category" class="form-select" onchange="this.form.submit()" style="max-width: 200px;">
                        <option value="">All Categories</option>
                        <c:forEach var="cat" items="${categories}">
                            <option value="${cat.id}" ${selectedCategoryId == cat.id ? 'selected' : ''}>${cat.name}</option>
                        </c:forEach>
                    </select>
                </form>
            </div>
            <div class="col-md-4 text-end">
                <a href="${pageContext.request.contextPath}/items/create" class="btn btn-primary">
                    <i class="bi bi-plus-circle me-2"></i>Add New Item
                </a>
                <a href="${pageContext.request.contextPath}/reports/items" class="btn btn-outline-secondary">
                    <i class="bi bi-file-pdf me-2"></i>Generate PDF
                </a>
            </div>
        </div>
        
        <div class="card shadow-sm">
            <div class="card-body p-0">
                <div class="table-responsive">
                    <table class="table table-hover mb-0 align-middle">
                        <thead class="table-light">
                            <tr>
                                <th class="ps-4">Item Code</th>
                                <th>Name</th>
                                <th>Category</th>
                                <th class="text-center">Quantity</th>
                                <th class="text-end">Unit Price</th>
                                <th class="text-end pe-4">Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="item" items="${items}">
                                <tr>
                                    <td class="ps-4 fw-medium">${item.itemCode}</td>
                                    <td>
                                        <div class="fw-bold text-dark">${item.itemName}</div>
                                        <small class="text-muted text-truncate d-inline-block" style="max-width: 200px;">
                                            ${item.description}
                                        </small>
                                    </td>
                                    <td><span class="badge bg-light text-dark border">${item.categoryName}</span></td>
                                    <td class="text-center">
                                        <c:choose>
                                            <c:when test="${item.quantity < 20}">
                                                <span class="badge bg-danger-subtle text-danger border border-danger-subtle">
                                                    ${item.quantity} (Low)
                                                </span>
                                            </c:when>
                                            <c:otherwise>
                                                <span class="badge bg-success-subtle text-success border border-success-subtle">
                                                    ${item.quantity}
                                                </span>
                                            </c:otherwise>
                                        </c:choose>
                                    </td>
                                    <td class="text-end font-monospace">
                                        Rp <fmt:formatNumber value="${item.unitPrice}" pattern="#,##0.00"/>
                                    </td>
                                    <td class="text-end pe-4">
                                        <div class="btn-group btn-group-sm">
                                            <a href="${pageContext.request.contextPath}/items/edit?id=${item.id}" 
                                               class="btn btn-outline-primary" title="Edit">
                                                <i class="bi bi-pencil"></i>
                                            </a>
                                            <button type="button" class="btn btn-outline-danger" 
                                                    onclick="confirmDelete('${item.id}', '${item.itemName}')" title="Delete">
                                                <i class="bi bi-trash"></i>
                                            </button>
                                        </div>
                                    </td>
                                </tr>
                            </c:forEach>
                            <c:if test="${empty items}">
                                <tr>
                                    <td colspan="6" class="text-center py-5 text-muted">
                                        <i class="bi bi-inbox fs-1 d-block mb-3"></i>
                                        No items found
                                    </td>
                                </tr>
                            </c:if>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>
    
    <!-- Toast Notification -->
    <div class="toast-container position-fixed bottom-0 end-0 p-3">
        <div id="liveToast" class="toast" role="alert" aria-live="assertive" aria-atomic="true">
            <div class="toast-header">
                <i class="bi bi-check-circle-fill text-success me-2"></i>
                <strong class="me-auto">Success</strong>
                <button type="button" class="btn-close" data-bs-dismiss="toast" aria-label="Close"></button>
            </div>
            <div class="toast-body" id="toastMessage">
                Action completed successfully.
            </div>
        </div>
    </div>
    
    <!-- Delete Form (Hidden) -->
    <form id="deleteForm" action="${pageContext.request.contextPath}/items/delete" method="POST" style="display: none;">
        <input type="hidden" name="id" id="deleteId">
    </form>

    <jsp:include page="../includes/footer.jsp" />
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <script>
        // Check for success parameter in URL
        const urlParams = new URLSearchParams(window.location.search);
        const success = urlParams.get('success');
        
        if (success) {
            const toast = new bootstrap.Toast(document.getElementById('liveToast'));
            const toastMessage = document.getElementById('toastMessage');
            
            if (success === 'created') {
                toastMessage.textContent = 'Item created successfully!';
            } else if (success === 'updated') {
                toastMessage.textContent = 'Item updated successfully!';
            } else if (success === 'deleted') {
                toastMessage.textContent = 'Item deleted successfully!';
            }
            
            toast.show();
            
            // Clean URL
            window.history.replaceState({}, document.title, window.location.pathname);
        }
        
        function confirmDelete(id, name) {
            if (confirm('Are you sure you want to delete "' + name + '"?\nThis action cannot be undone.')) {
                document.getElementById('deleteId').value = id;
                document.getElementById('deleteForm').submit();
            }
        }
    </script>
</body>
</html>
