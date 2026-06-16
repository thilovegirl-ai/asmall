<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<h2 class="mb-4"><i class="bi bi-heart-fill text-danger"></i> Tiểu phẩm yêu thích</h2>

<div class="row row-cols-1 row-cols-md-2 row-cols-lg-3 g-4">
    <c:forEach var="video" items="${favoriteVideos}">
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
                        <button class="btn btn-danger btn-sm unlike-btn" data-video="${video.id}">
                            <i class="bi bi-heart-fill"></i> Bỏ thích
                        </button>
                        <a href="${pageContext.request.contextPath}/share?id=${video.id}" class="btn btn-outline-primary btn-sm">
                            <i class="bi bi-share"></i> Share
                        </a>
                    </div>
                </div>
            </div>
        </div>
    </c:forEach>
</div>

<c:if test="${empty favoriteVideos}">
    <div class="text-center py-5">
        <i class="bi bi-heart" style="font-size: 3rem; color: #ccc;"></i>
        <h3 class="mt-3 text-muted">Chưa có tiểu phẩm yêu thích nào</h3>
        <p class="text-muted">Hãy khám phá và thích những tiểu phẩm bạn yêu thích!</p>
        <a href="${pageContext.request.contextPath}/home" class="btn btn-primary mt-3">
            <i class="bi bi-collection-play"></i> Xem tiểu phẩm
        </a>
    </div>
</c:if>