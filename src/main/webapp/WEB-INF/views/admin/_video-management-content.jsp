<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<div class="row">
    <!-- Video Form -->
    <div class="col-lg-4">
        <div class="card shadow-sm mb-4">
            <div class="card-header bg-primary text-white">
                <h5 class="mb-0">
                    <c:choose>
                        <c:when test="${not empty editVideo}">
                            <i class="bi bi-pencil"></i> Sửa video
                        </c:when>
                        <c:otherwise>
                            <i class="bi bi-plus-circle"></i> Thêm video
                        </c:otherwise>
                    </c:choose>
                </h5>
            </div>
            <div class="card-body">
                <form action="${pageContext.request.contextPath}/admin/videos" method="post" id="videoForm">
                    <input type="hidden" name="action" value="${not empty editVideo ? 'update' : 'create'}">
                    <c:if test="${not empty editVideo}">
                        <input type="hidden" name="id" value="${editVideo.id}">
                    </c:if>
                    
                    <div class="mb-3">
                        <label for="id" class="form-label">YouTube ID</label>
                        <input type="text" class="form-control" id="id" name="id" 
                               value="${editVideo.id}" ${not empty editVideo ? 'readonly' : 'required'}>
                        <div class="form-text">Ví dụ: dQw4w9WgXcQ</div>
                    </div>
                    
                    <div class="mb-3">
                        <label for="title" class="form-label">Tiêu đề</label>
                        <input type="text" class="form-control" id="title" name="title" 
                               value="${editVideo.title}" required>
                    </div>
                    
                    <div class="mb-3">
                        <label for="poster" class="form-label">Poster URL</label>
                        <input type="text" class="form-control" id="poster" name="poster" 
                               value="${editVideo.poster}" placeholder="Để trống để dùng mặc định">
                    </div>
                    
                    <div class="mb-3">
                        <label for="views" class="form-label">Lượt xem</label>
                        <input type="number" class="form-control" id="views" name="views" 
                               value="${editVideo.views}" min="0">
                    </div>
                    
                    <div class="mb-3">
                        <label for="description" class="form-label">Mô tả</label>
                        <textarea class="form-control" id="description" name="description" rows="3">${editVideo.description}</textarea>
                    </div>
                    
                    <div class="mb-3">
                        <label class="form-label">Trạng thái</label>
                        <div class="form-check">
                            <input class="form-check-input" type="radio" name="active" id="activeOn" value="on" 
                                   ${editVideo == null || editVideo.active ? 'checked' : ''}>
                            <label class="form-check-label" for="activeOn">Hoạt động</label>
                        </div>
                        <div class="form-check">
                            <input class="form-check-input" type="radio" name="active" id="activeOff" value="off"
                                   ${editVideo != null && !editVideo.active ? 'checked' : ''}>
                            <label class="form-check-label" for="activeOff">Không hoạt động</label>
                        </div>
                    </div>
                    
                    <div class="d-grid gap-2">
                        <button type="submit" class="btn btn-primary">
                            <c:choose>
                                <c:when test="${not empty editVideo}">
                                    <i class="bi bi-pencil"></i> Cập nhật
                                </c:when>
                                <c:otherwise>
                                    <i class="bi bi-plus-circle"></i> Thêm mới
                                </c:otherwise>
                            </c:choose>
                        </button>
                        <a href="${pageContext.request.contextPath}/admin/videos" class="btn btn-secondary">
                            <i class="bi bi-arrow-counterclockwise"></i> Làm mới
                        </a>
                        <c:if test="${not empty editVideo}">
                            <button type="button" class="btn btn-danger" onclick="confirmDelete('${editVideo.id}')">
                                <i class="bi bi-trash"></i> Xóa
                            </button>
                        </c:if>
                    </div>
                </form>
                
                <c:if test="${not empty editVideo}">
                    <form action="${pageContext.request.contextPath}/admin/videos" method="post" id="deleteForm">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="id" value="${editVideo.id}">
                    </form>
                </c:if>
            </div>
        </div>
    </div>
    
    <!-- Video List -->
    <div class="col-lg-8">
        <div class="card shadow-sm">
            <div class="card-header bg-secondary text-white">
                <h5 class="mb-0"><i class="bi bi-list"></i> Danh sách video</h5>
            </div>
            <div class="card-body">
                <div class="table-responsive">
                    <table class="table table-hover">
                        <thead>
                            <tr>
                                <th>#</th>
                                <th>Poster</th>
                                <th>Tiêu đề</th>
                                <th>Lượt xem</th>
                                <th>Trạng thái</th>
                                <th>Thao tác</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="video" items="${videos}" varStatus="status">
                                <tr>
                                    <td>${status.index + 1 + (currentPage - 1) * 10}</td>
                                    <td>
                                        <img src="${video.poster}" alt="${video.title}" style="width: 60px; height: 45px; object-fit: cover; border-radius: 4px;">
                                    </td>
                                    <td>${video.title}</td>
                                    <td>${video.views}</td>
                                    <td>
                                        <span class="badge ${video.active ? 'bg-success' : 'bg-danger'}">
                                            ${video.active ? 'Active' : 'Inactive'}
                                        </span>
                                    </td>
                                    <td>
                                        <a href="${pageContext.request.contextPath}/admin/videos?action=edit&id=${video.id}" 
                                           class="btn btn-sm btn-outline-primary">
                                            <i class="bi bi-pencil"></i>
                                        </a>
                                    </td>
                                </tr>
                            </c:forEach>
                            <c:if test="${empty videos}">
                                <tr>
                                    <td colspan="6" class="text-center">Không có video nào</td>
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
                    Tổng số: ${totalVideos} video
                </div>
            </div>
        </div>
    </div>
</div>

<script>
function confirmDelete(videoId) {
    if (confirm('Bạn có chắc chắn muốn xóa video này không?')) {
        document.getElementById('deleteForm').submit();
    }
}
</script>