<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><c:choose><c:when test="${not empty item}">Edit Item</c:when><c:otherwise>Add New Item</c:otherwise></c:choose> - Inventory Management System</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
    <%@ include file="/includes/header.jsp" %>
    
    <div class="container mt-4">
        <div class="row">
            <div class="col-md-8 offset-md-2">
                <div class="card border-0 shadow-sm">
                    <div class="card-header bg-white py-3">
                        <h4 class="mb-0">
                            <c:choose>
                                <c:when test="${not empty item}">
                                    <i class="bi bi-pencil-square me-2"></i>Edit Item
                                </c:when>
                                <c:otherwise>
                                    <i class="bi bi-plus-circle me-2"></i>Add New Item
                                </c:otherwise>
                            </c:choose>
                        </h4>
                    </div>
                    <div class="card-body">
                        <form method="POST" action="${pageContext.request.contextPath}/items/<c:choose><c:when test='${not empty item}'>edit</c:when><c:otherwise>create</c:otherwise></c:choose>">
                            <c:if test="${not empty item}">
                                <input type="hidden" name="id" value="${item.id}">
                            </c:if>
                            
                            <div class="row">
                                <div class="col-md-6 mb-3">
                                    <label for="itemCode" class="form-label">Item Code <span class="text-danger">*</span></label>
                                    <input type="text" class="form-control" id="itemCode" name="itemCode" 
                                           value="${item.itemCode}" required maxlength="50">
                                    <div class="form-text">Unique identifier for the item</div>
                                </div>
                                
                                <div class="col-md-6 mb-3">
                                    <label for="itemName" class="form-label">Item Name <span class="text-danger">*</span></label>
                                    <input type="text" class="form-control" id="itemName" name="itemName" 
                                           value="${item.itemName}" required maxlength="100">
                                </div>
                            </div>
                            
                            <div class="row">
                                <div class="col-md-6 mb-3">
                                    <label for="categoryId" class="form-label">Category <span class="text-danger">*</span></label>
                                    <select class="form-select" id="categoryId" name="categoryId" required>
                                        <option value="">Select Category</option>
                                        <c:forEach var="cat" items="${categories}">
                                            <option value="${cat.id}" ${item.categoryId == cat.id ? 'selected' : ''}>${cat.name}</option>
                                        </c:forEach>
                                    </select>
                                </div>
                                
                                <div class="col-md-6 mb-3">
                                    <label for="quantity" class="form-label">Quantity <span class="text-danger">*</span></label>
                                    <input type="number" class="form-control" id="quantity" name="quantity" 
                                           value="${item.quantity != null ? item.quantity : 0}" required min="0">
                                </div>
                            </div>
                            
                            <div class="mb-3">
                                <label for="unitPrice" class="form-label">Unit Price (Rp) <span class="text-danger">*</span></label>
                                <input type="number" class="form-control" id="unitPrice" name="unitPrice" 
                                       value="${item.unitPrice}" required min="0" step="0.01">
                            </div>
                            
                            <div class="mb-3">
                                <label for="description" class="form-label">Description</label>
                                <textarea class="form-control" id="description" name="description" 
                                          rows="3" maxlength="500">${item.description}</textarea>
                                <div class="form-text">Optional description or notes about the item</div>
                            </div>
                            
                            <div class="d-flex gap-2 mt-4">
                                <button type="submit" class="btn btn-primary">
                                    <i class="bi bi-save me-2"></i>
                                    <c:choose>
                                        <c:when test="${not empty item}">Update Item</c:when>
                                        <c:otherwise>Create Item</c:otherwise>
                                    </c:choose>
                                </button>
                                <a href="${pageContext.request.contextPath}/items" class="btn btn-outline-secondary">
                                    <i class="bi bi-x-circle me-2"></i>Cancel
                                </a>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </div>
    
    <%@ include file="/includes/footer.jsp" %>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
