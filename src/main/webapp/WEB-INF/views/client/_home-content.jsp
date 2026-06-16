<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<h2 class="mb-4"><i class="bi bi-collection-play"></i> Danh sách tiểu phẩm</h2>

<div class="row row-cols-1 row-cols-md-2 row-cols-lg-3 g-4">
    <c:forEach var="video" items="${videos}">
        <div class="col">
            <div class="card h-100 shadow-sm hover-shadow">
                <a href="${pageContext.request.contextPath}/detail?id=${video.id}" class="text-decoration-none">
                    <img src="${video.poster}" class="card-img-top" alt="${video.title}" style="height: 200px; object-fit: cover;">
                </a>
                <div class="card-body">
                    <h5 class="card-title">
                        <a href="${pageContext.request.contextPath}/detail?id=${video.id}" class="text-decoration-none text-dark">
                            ${video.title}
                        </a>
                    </h5>
                    <p class="card-text text-muted small">
                        <i class="bi bi-eye"></i> ${video.views} lượt xem
                    </p>
                    <div class="d-flex gap-2">
                        <c:choose>
                            <c:when test="${not empty sessionScope.user}">
                                <button class="btn btn-outline-danger btn-sm like-btn" data-video="${video.id}">
                                    <i class="bi bi-heart"></i> Like
                                </button>
                                <a href="${pageContext.request.contextPath}/share?id=${video.id}" class="btn btn-outline-primary btn-sm">
                                    <i class="bi bi-share"></i> Share
                                </a>
                            </c:when>
                            <c:otherwise>
                                <button class="btn btn-outline-secondary btn-sm" disabled>
                                    <i class="bi bi-heart"></i> Like
                                </button>
                                <button class="btn btn-outline-secondary btn-sm" disabled>
                                    <i class="bi bi-share"></i> Share
                                </button>
                            </c:otherwise>
                        </c:choose>
                    </div>
                </div>
            </div>
        </div>
    </c:forEach>
</div>

<c:if test="${empty videos}">
    <div class="text-center py-5">
        <i class="bi bi-emoji-frown" style="font-size: 3rem;"></i>
        <h3 class="mt-3">Không có tiểu phẩm nào</h3>
    </div>
</c:if>

<!-- Pagination -->
<c:if test="${totalPages > 1}">
    <nav aria-label="Page navigation" class="mt-4">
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