<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<div>
    <h4 class="mb-4"><i class="bi bi-bar-chart"></i> Báo cáo - Thống kê</h4>
    
    <!-- Filter -->
    <div class="card shadow-sm mb-4">
        <div class="card-body">
            <form method="get" class="row g-3 align-items-end">
                <div class="col-md-6">
                    <label for="videoId" class="form-label">Chọn video</label>
                    <select class="form-select" id="videoId" name="videoId" onchange="this.form.submit()">
                        <option value="">-- Tất cả video --</option>
                        <c:forEach var="video" items="${allVideos}">
                            <option value="${video.id}" ${video.id == selectedVideoId ? 'selected' : ''}>
                                ${video.title}
                            </option>
                        </c:forEach>
                    </select>
                </div>
                <div class="col-md-6">
                    <a href="${pageContext.request.contextPath}/admin/reports" class="btn btn-secondary">
                        <i class="bi bi-arrow-counterclockwise"></i> Làm mới
                    </a>
                </div>
            </form>
        </div>
    </div>
    
    <!-- Statistics -->
    <div class="card shadow-sm mb-4">
        <div class="card-header bg-primary text-white">
            <h5 class="mb-0"><i class="bi bi-star"></i> Thống kê số người yêu thích</h5>
        </div>
        <div class="card-body">
            <div class="table-responsive">
                <table class="table table-hover">
                    <thead>
                        <tr>
                            <th>#</th>
                            <th>Tiêu đề video</th>
                            <th>Số lượt thích</th>
                            <th>Ngày thích gần nhất</th>
                            <th>Ngày thích sớm nhất</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="stat" items="${favoriteStats}" varStatus="status">
                            <tr>
                                <td>${status.index + 1}</td>
                                <td>${stat[1]}</td>
                                <td>
                                    <span class="badge bg-danger">${stat[2]}</span>
                                </td>
                                <td>
                                    <c:if test="${not empty stat[4]}">
                                        <fmt:formatDate value="${stat[4]}" pattern="dd/MM/yyyy HH:mm"/>
                                    </c:if>
                                    <c:if test="${empty stat[4]}">
                                        <span class="text-muted">Chưa có</span>
                                    </c:if>
                                </td>
                                <td>
                                    <c:if test="${not empty stat[3]}">
                                        <fmt:formatDate value="${stat[3]}" pattern="dd/MM/yyyy HH:mm"/>
                                    </c:if>
                                    <c:if test="${empty stat[3]}">
                                        <span class="text-muted">Chưa có</span>
                                    </c:if>
                                </td>
                            </tr>
                        </c:forEach>
                        <c:if test="${empty favoriteStats}">
                            <tr>
                                <td colspan="5" class="text-center">Chưa có dữ liệu thống kê</td>
                            </tr>
                        </c:if>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
    
    <!-- Favorite Users -->
    <c:if test="${not empty selectedVideoId}">
        <div class="card shadow-sm mb-4">
            <div class="card-header bg-success text-white">
                <h5 class="mb-0"><i class="bi bi-heart-fill"></i> Người yêu thích video</h5>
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
                                <th>Ngày thích</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="favorite" items="${favoriteUsers}" varStatus="status">
                                <tr>
                                    <td>${status.index + 1}</td>
                                    <td>${favorite.userId}</td>
                                    <td>${favorite.userFullname}</td>
                                    <td>${favorite.userEmail}</td>
                                    <td>
                                        <fmt:formatDate value="${favorite.likeDate}" pattern="dd/MM/yyyy HH:mm"/>
                                    </td>
                                </tr>
                            </c:forEach>
                            <c:if test="${empty favoriteUsers}">
                                <tr>
                                    <td colspan="5" class="text-center">Chưa có ai yêu thích video này</td>
                                </tr>
                            </c:if>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </c:if>
    
    <!-- Shares -->
    <c:if test="${not empty selectedVideoId}">
        <div class="card shadow-sm">
            <div class="card-header bg-info text-white">
                <h5 class="mb-0"><i class="bi bi-share"></i> Chia sẻ video</h5>
            </div>
            <div class="card-body">
                <div class="table-responsive">
                    <table class="table table-hover">
                        <thead>
                            <tr>
                                <th>#</th>
                                <th>Người gửi</th>
                                <th>Email người gửi</th>
                                <th>Email người nhận</th>
                                <th>Ngày gửi</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="share" items="${shares}" varStatus="status">
                                <tr>
                                    <td>${status.index + 1}</td>
                                    <td>${share.userFullname}</td>
                                    <td>${share.userEmail}</td>
                                    <td>${share.emails}</td>
                                    <td>
                                        <fmt:formatDate value="${share.shareDate}" pattern="dd/MM/yyyy HH:mm"/>
                                    </td>
                                </tr>
                            </c:forEach>
                            <c:if test="${empty shares}">
                                <tr>
                                    <td colspan="5" class="text-center">Chưa có chia sẻ nào cho video này</td>
                                </tr>
                            </c:if>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </c:if>
</div>