<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<div class="row">
    <!-- User Form -->
    <div class="col-lg-4">
        <div class="card shadow-sm mb-4">
            <div class="card-header bg-primary text-white">
                <h5 class="mb-0">
                    <c:choose>
                        <c:when test="${not empty editUser}">
                            <i class="bi bi-pencil"></i> Sửa người dùng
                        </c:when>
                        <c:otherwise>
                            <i class="bi bi-person"></i> Thông tin người dùng
                        </c:otherwise>
                    </c:choose>
                </h5>
            </div>
            <div class="card-body">
                <form action="${pageContext.request.contextPath}/admin/users" method="post" id="userForm">
                    <input type="hidden" name="action" value="update">
                    
                    <div class="mb-3">
                        <label for="id" class="form-label">Tên đăng nhập</label>
                        <input type="text" class="form-control" id="id" name="id" 
                               value="${editUser.id}" readonly>
                    </div>
                    
                    <div class="mb-3">
                        <label for="password" class="form-label">Mật khẩu mới</label>
                        <input type="password" class="form-control" id="password" name="password" 
                               placeholder="Để trống nếu không đổi">
                    </div>
                    
                    <div class="mb-3">
                        <label for="fullname" class="form-label">Họ và tên</label>
                        <input type="text" class="form-control" id="fullname" name="fullname" 
                               value="${editUser.fullname}" required>
                    </div>
                    
                    <div class="mb-3">
                        <label for="email" class="form-label">Email</label>
                        <input type="email" class="form-control" id="email" name="email" 
                               value="${editUser.email}" required>
                    </div>
                    
                    <div class="mb-3 form-check">
                        <input class="form-check-input" type="checkbox" id="isAdmin" name="isAdmin" 
                               ${editUser.admin ? 'checked' : ''}>
                        <label class="form-check-label" for="isAdmin">
                            Quản trị viên
                        </label>
                    </div>
                    
                    <div class="d-grid gap-2">
                        <button type="submit" class="btn btn-primary" ${empty editUser ? 'disabled' : ''}>
                            <i class="bi bi-save"></i> Cập nhật
                        </button>
                        <a href="${pageContext.request.contextPath}/admin/users" class="btn btn-secondary">
                            <i class="bi bi-arrow-counterclockwise"></i> Làm mới
                        </a>
                        <c:if test="${not empty editUser && !editUser.admin}">
                            <button type="button" class="btn btn-danger" onclick="confirmDelete('${editUser.id}')">
                                <i class="bi bi-trash"></i> Xóa
                            </button>
                        </c:if>
                    </div>
                </form>
                
                <c:if test="${not empty editUser && !editUser.admin}">
                    <form action="${pageContext.request.contextPath}/admin/users" method="post" id="deleteForm">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="id" value="${editUser.id}">
                    </form>
                </c:if>
            </div>
        </div>
    </div>
    
    <!-- User List -->
    <div class="col-lg-8">
        <div class="card shadow-sm">
            <div class="card-header bg-secondary text-white">
                <h5 class="mb-0"><i class="bi bi-people"></i> Danh sách người dùng</h5>
            </div>
            <div class="card-body">
                <div class="table-responsive">
                    <table class="table table-hover">
                        <thead>
                            <tr>
                                <th>#</th>
                                <th>Tên đăng nhập</th>
                                <th>Họ tên</th>
                                <th>Email</th>
                                <th>Vai trò</th>
                                <th>Thao tác</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="user" items="${users}" varStatus="status">
                                <tr>
                                    <td>${status.index + 1 + (currentPage - 1) * 10}</td>
                                    <td>${user.id}</td>
                                    <td>${user.fullname}</td>
                                    <td>${user.email}</td>
                                    <td>
                                        <span class="badge ${user.admin ? 'bg-danger' : 'bg-secondary'}">
                                            ${user.admin ? 'Admin' : 'User'}
                                        </span>
                                    </td>
                                    <td>
                                        <a href="${pageContext.request.contextPath}/admin/users?action=edit&id=${user.id}" 
                                           class="btn btn-sm btn-outline-primary">
                                            <i class="bi bi-pencil"></i>
                                        </a>
                                    </td>
                                </tr>
                            </c:forEach>
                            <c:if test="${empty users}">
                                <tr>
                                    <td colspan="6" class="text-center">Không có người dùng nào</td>
                                </tr>
                            </c:if>
                        </tbody>
                    </table>
                </div>
                
                <!-- Pagination -->
                <c:if test="${totalPages > 1}">
                    <nav aria-label="Page navigation">
                        <ul class="pagination justify-content-center">
                            <li class="page-item ${currentPage == 1 ? 'disabled' : ''}">
                                <a class="page-link" href="?page=1"><i class="bi bi-chevron-double-left"></i></a>
                            </li>
                            <li class="page-item ${currentPage == 1 ? 'disabled' : ''}">
                                <a class="page-link" href="?page=${currentPage - 1}"><i class="bi bi-chevron-left"></i></a>
                            </li>
                            
                            <c:forEach begin="1" end="${totalPages}" var="i">
                                <c:if test="${i >= currentPage - 2 && i <= currentPage + 2}">
                                    <li class="page-item ${i == currentPage ? 'active' : ''}">
                                        <a class="page-link" href="?page=${i}">${i}</a>
                                    </li>
                                </c:if>
                            </c:forEach>
                            
                            <li class="page-item ${currentPage == totalPages ? 'disabled' : ''}">
                                <a class="page-link" href="?page=${currentPage + 1}"><i class="bi bi-chevron-right"></i></a>
                            </li>
                            <li class="page-item ${currentPage == totalPages ? 'disabled' : ''}">
                                <a class="page-link" href="?page=${totalPages}"><i class="bi bi-chevron-double-right"></i></a>
                            </li>
                        </ul>
                    </nav>
                </c:if>
                
                <div class="text-muted small">
                    Tổng số: ${totalUsers} người dùng
                </div>
            </div>
        </div>
    </div>
</div>

<script>
function confirmDelete(userId) {
    if (confirm('Bạn có chắc chắn muốn xóa người dùng này không?')) {
        document.getElementById('deleteForm').submit();
    }
}
</script>