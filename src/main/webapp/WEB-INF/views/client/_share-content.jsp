<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<div class="row justify-content-center">
    <div class="col-md-8 col-lg-6">
        <div class="card shadow-sm">
            <div class="card-header bg-primary text-white">
                <h4 class="mb-0"><i class="bi bi-share"></i> Chia sẻ video</h4>
            </div>
            <div class="card-body">
                <div class="mb-3">
                    <h5>${video.title}</h5>
                    <img src="${video.poster}" alt="${video.title}" style="width: 100%; max-height: 200px; object-fit: cover; border-radius: 8px;">
                </div>
                
                <form action="${pageContext.request.contextPath}/share" method="post">
                    <input type="hidden" name="videoId" value="${video.id}">
                    
                    <div class="mb-3">
                        <label for="emails" class="form-label">Email người nhận</label>
                        <textarea class="form-control" id="emails" name="emails" rows="3" 
                                  placeholder="Nhập email, cách nhau bằng dấu phẩy hoặc chấm phẩy&#10;Ví dụ: friend1@gmail.com, friend2@gmail.com" 
                                  required>${param.emails}</textarea>
                        <div class="form-text">Có thể nhập nhiều email, cách nhau bằng dấu phẩy (,) hoặc chấm phẩy (;)</div>
                    </div>
                    
                    <div class="d-flex gap-2">
                        <button type="submit" class="btn btn-primary">
                            <i class="bi bi-send"></i> Gửi
                        </button>
                        <a href="${pageContext.request.contextPath}/detail?id=${video.id}" class="btn btn-secondary">
                            <i class="bi bi-arrow-left"></i> Quay lại
                        </a>
                    </div>
                </form>
            </div>
        </div>
    </div>
</div>