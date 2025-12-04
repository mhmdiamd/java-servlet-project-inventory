<%@ page contentType="text/html;charset=UTF-8" language="java" isErrorPage="true" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Error - Inventory Management System</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css">
</head>
<body>
    <div class="container mt-5">
        <div class="row">
            <div class="col-md-6 offset-md-3">
                <div class="card border-0 shadow-sm">
                    <div class="card-body text-center py-5">
                        <i class="bi bi-exclamation-triangle text-danger" style="font-size: 4rem;"></i>
                        <h2 class="mt-3">Oops! An Error Occurred</h2>
                        <p class="text-muted mt-3">
                            <strong>Error Code:</strong> <%= request.getAttribute("jakarta.servlet.error.status_code") != null ? request.getAttribute("jakarta.servlet.error.status_code") : "Unknown" %>
                        </p>
                        <p class="text-muted">
                            <strong>Message:</strong> <%= request.getAttribute("jakarta.servlet.error.message") != null ? request.getAttribute("jakarta.servlet.error.message") : "An unexpected error occurred" %>
                        </p>
                        <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-primary mt-3">
                            <i class="bi bi-house me-2"></i>Back to Dashboard
                        </a>
                    </div>
                </div>
            </div>
        </div>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
