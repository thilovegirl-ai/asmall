<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<div class="row">
    <!-- Video Player -->
    <div class="col-lg-8">
        <div class="card shadow-sm">
            <div class="card-body p-0">
                <div class="ratio ratio-16x9">
                    <iframe src="https://www.youtube.com/embed/${video.id}" 
                            title="${video.title}" 
                            frameborder="0" 
                            allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture" 
                            allowfullscreen>
                    </iframe>
                </div>
            </div>
            <div class="card-body">
                <h4>${video.title}</h4>
                <p class="text-muted"><i class="bi bi-eye"></i> ${video.views} lượt xem</p>
                <p>${video.description}</p>
                <div class="d-flex gap-2">
                    <c:choose>
                        <c:when test="${not empty sessionScope.user}">
                            <c:choose>
                                <c:when test="${isLiked}">
                                    <button class="btn btn-danger like-btn" data-video="${video.id}" data-action="unlike">
                                        <i class="bi bi-heart-fill"></i> Bỏ thích
                                    </button>
                                </c:when>
                                <c:otherwise>
                                    <button class="btn btn-outline-danger like-btn" data-video="${video.id}" data-action="like">
                                        <i class="bi bi-heart"></i> Thích
                                    </button>
                                </c:otherwise>
                            </c:choose>
                            <a href="${pageContext.request.contextPath}/share?id=${video.id}" class="btn btn-outline-primary">
                                <i class="bi bi-share"></i> Chia sẻ
                            </a>
                        </c:when>
                        <c:otherwise>
                            <button class="btn btn-outline-secondary" disabled>Thích</button>
                            <button class="btn btn-outline-secondary" disabled>Chia sẻ</button>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>
        </div>
    </div>
    
    <!-- Watched Videos -->
    <div class="col-lg-4">
        <h5 class="mb-3"><i class="bi bi-clock-history"></i> Đã xem gần đây</h5>
        <c:if test="${not empty watchedVideos}">
            <div class="list-group">
                <c:forEach var="watched" items="${watchedVideos}">
                    <a href="${pageContext.request.contextPath}/detail?id=${watched.id}" 
                       class="list-group-item list-group-item-action d-flex align-items-center">
                        <img src="${watched.poster}" alt="${watched.title}" style="width: 60px; height: 45px; object-fit: cover; border-radius: 4px;">
                        <div class="ms-3">
                            <h6 class="mb-0">${watched.title}</h6>
                            <small class="text-muted"><i class="bi bi-eye"></i> ${watched.views}</small>
                        </div>
                    </a>
                </c:forEach>
            </div>
        </c:if>
        <c:if test="${empty watchedVideos}">
            <p class="text-muted">Chưa có video nào được xem.</p>
        </c:if>
    </div>
</div>