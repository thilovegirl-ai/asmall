<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>500 - Lỗi máy chủ</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
    <div class="container d-flex justify-content-center align-items-center" style="min-height: 100vh;">
        <div class="text-center">
            <h1 class="display-1 text-danger">500</h1>
            <h2 class="mb-4">Lỗi máy chủ nội bộ</h2>
            <p class="text-muted">Đã xảy ra lỗi khi xử lý yêu cầu của bạn. Vui lòng thử lại sau.</p>
            <a href="${pageContext.request.contextPath}/home" class="btn btn-primary">
                <i class="bi bi-house"></i> Về trang chủ
            </a>
        </div>
    </div>
</body>
</html>