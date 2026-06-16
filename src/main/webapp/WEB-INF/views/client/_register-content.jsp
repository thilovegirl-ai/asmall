<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<div class="row justify-content-center">
    <div class="col-md-6 col-lg-5">
        <div class="card shadow-sm">
            <div class="card-header bg-success text-white">
                <h4 class="mb-0"><i class="bi bi-person-plus"></i> Đăng ký tài khoản</h4>
            </div>
            <div class="card-body">
                <form action="${pageContext.request.contextPath}/register" method="post">
                    <div class="mb-3">
                        <label for="username" class="form-label">Tên đăng nhập *</label>
                        <input type="text" class="form-control" id="username" name="username" 
                               placeholder="Ít nhất 3 ký tự (chữ, số, _)" 
                               value="${param.username}" required autofocus>
                    </div>
                    
                    <div class="mb-3">
                        <label for="password" class="form-label">Mật khẩu *</label>
                        <input type="password" class="form-control" id="password" name="password" 
                               placeholder="Ít nhất 6 ký tự" required>
                    </div>
                    
                    <div class="mb-3">
                        <label for="fullname" class="form-label">Họ và tên *</label>
                        <input type="text" class="form-control" id="fullname" name="fullname" 
                               value="${param.fullname}" required>
                    </div>
                    
                    <div class="mb-3">
                        <label for="email" class="form-label">Email *</label>
                        <input type="email" class="form-control" id="email" name="email" 
                               value="${param.email}" required>
                    </div>
                    
                    <button type="submit" class="btn btn-success w-100">
                        <i class="bi bi-person-plus"></i> Đăng ký
                    </button>
                </form>
                
                <hr>
                
                <div class="text-center">
                    <p class="mb-0">
                        Đã có tài khoản? <a href="${pageContext.request.contextPath}/login">Đăng nhập</a>
                    </p>
                </div>
            </div>
        </div>
    </div>
</div>