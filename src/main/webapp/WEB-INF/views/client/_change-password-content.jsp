<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<div class="row justify-content-center">
    <div class="col-md-6 col-lg-5">
        <div class="card shadow-sm">
            <div class="card-header bg-info text-white">
                <h4 class="mb-0"><i class="bi bi-lock"></i> Đổi mật khẩu</h4>
            </div>
            <div class="card-body">
                <form action="${pageContext.request.contextPath}/change-password" method="post">
                    <div class="mb-3">
                        <label for="username" class="form-label">Tên đăng nhập</label>
                        <input type="text" class="form-control" id="username" 
                               value="${sessionScope.user.id}" disabled>
                        <input type="hidden" name="username" value="${sessionScope.user.id}">
                    </div>
                    
                    <div class="mb-3">
                        <label for="currentPassword" class="form-label">Mật khẩu hiện tại</label>
                        <input type="password" class="form-control" id="currentPassword" 
                               name="currentPassword" required autofocus>
                    </div>
                    
                    <div class="mb-3">
                        <label for="newPassword" class="form-label">Mật khẩu mới</label>
                        <input type="password" class="form-control" id="newPassword" 
                               name="newPassword" placeholder="Ít nhất 6 ký tự" required>
                    </div>
                    
                    <div class="mb-3">
                        <label for="confirmPassword" class="form-label">Xác nhận mật khẩu mới</label>
                        <input type="password" class="form-control" id="confirmPassword" 
                               name="confirmPassword" required>
                    </div>
                    
                    <button type="submit" class="btn btn-info w-100">
                        <i class="bi bi-check-lg"></i> Đổi mật khẩu
                    </button>
                </form>
            </div>
        </div>
    </div>
</div>