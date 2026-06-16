package com.oe.entertainment.servlet.admin;

import com.oe.entertainment.dao.VideoDAO;
import com.oe.entertainment.entity.Video;
import com.oe.entertainment.util.PaginationUtil;
import com.oe.entertainment.util.ValidationUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/admin/videos")
public class AdminVideoServlet extends HttpServlet {
    
    private VideoDAO videoDAO = new VideoDAO();
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int page = PaginationUtil.getPageFromRequest(req.getParameter("page"));
        int pageSize = PaginationUtil.ADMIN_PAGE_SIZE;
        String action = req.getParameter("action");
        String id = req.getParameter("id");
        
        try {
            int totalVideos = videoDAO.countAll();
            int totalPages = PaginationUtil.getTotalPages(totalVideos, pageSize);
            
            if (page < 1) page = 1;
            if (page > totalPages && totalPages > 0) page = totalPages;
            
            int offset = PaginationUtil.getOffset(page, pageSize);
            List<Video> videos = videoDAO.findAllAdmin(offset, pageSize);
            
            req.setAttribute("videos", videos);
            req.setAttribute("currentPage", page);
            req.setAttribute("totalPages", totalPages);
            req.setAttribute("totalVideos", totalVideos);
            
            if ("edit".equals(action) && id != null) {
                Video video = videoDAO.findById(id);
                if (video != null) {
                    req.setAttribute("editVideo", video);
                }
            }
            
            req.getRequestDispatcher("/WEB-INF/views/admin/video-management.jsp").forward(req, resp);
            
        } catch (SQLException e) {
            e.printStackTrace();
            req.setAttribute("error", "Không thể tải danh sách video");
            req.getRequestDispatcher("/WEB-INF/views/admin/video-management.jsp").forward(req, resp);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        
        try {
            if ("create".equals(action)) {
                handleCreate(req);
            } else if ("update".equals(action)) {
                handleUpdate(req);
            } else if ("delete".equals(action)) {
                handleDelete(req);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            req.setAttribute("error", "Đã xảy ra lỗi: " + e.getMessage());
        }
        
        resp.sendRedirect(req.getContextPath() + "/admin/videos");
    }
    
    private void handleCreate(HttpServletRequest req) throws SQLException {
        String id = ValidationUtil.sanitize(req.getParameter("id"));
        String title = ValidationUtil.sanitize(req.getParameter("title"));
        String poster = ValidationUtil.sanitize(req.getParameter("poster"));
        String description = ValidationUtil.sanitize(req.getParameter("description"));
        String active = req.getParameter("active");
        
        if (!ValidationUtil.isNotEmpty(id) || !ValidationUtil.isNotEmpty(title)) {
            throw new SQLException("Vui lòng nhập đầy đủ thông tin");
        }
        
        if (videoDAO.findById(id) != null) {
            throw new SQLException("ID video đã tồn tại");
        }
        
        Video video = new Video();
        video.setId(id);
        video.setTitle(title);
        video.setPoster(poster != null ? poster : "https://img.youtube.com/vi/" + id + "/0.jpg");
        video.setDescription(description);
        video.setActive("on".equals(active));
        
        videoDAO.insert(video);
    }
    
    private void handleUpdate(HttpServletRequest req) throws SQLException {
        String id = ValidationUtil.sanitize(req.getParameter("id"));
        String title = ValidationUtil.sanitize(req.getParameter("title"));
        String poster = ValidationUtil.sanitize(req.getParameter("poster"));
        String description = ValidationUtil.sanitize(req.getParameter("description"));
        String viewsStr = req.getParameter("views");
        String active = req.getParameter("active");
        
        if (!ValidationUtil.isNotEmpty(id) || !ValidationUtil.isNotEmpty(title)) {
            throw new SQLException("Vui lòng nhập đầy đủ thông tin");
        }
        
        Video video = videoDAO.findById(id);
        if (video == null) {
            throw new SQLException("Video không tồn tại");
        }
        
        video.setTitle(title);
        video.setPoster(poster != null ? poster : "https://img.youtube.com/vi/" + id + "/0.jpg");
        video.setDescription(description);
        if (viewsStr != null && !viewsStr.isEmpty()) {
            try {
                video.setViews(Integer.parseInt(viewsStr));
            } catch (NumberFormatException e) {
                // Keep current views
            }
        }
        video.setActive("on".equals(active));
        
        videoDAO.update(video);
    }
    
    private void handleDelete(HttpServletRequest req) throws SQLException {
        String id = req.getParameter("id");
        if (id != null) {
            videoDAO.delete(id);
        }
    }
}