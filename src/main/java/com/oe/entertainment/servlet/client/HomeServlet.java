package com.oe.entertainment.servlet.client;

import com.oe.entertainment.dao.VideoDAO;
import com.oe.entertainment.entity.Video;
import com.oe.entertainment.util.PaginationUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {
    
    private VideoDAO videoDAO = new VideoDAO();
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int page = PaginationUtil.getPageFromRequest(req.getParameter("page"));
        int pageSize = PaginationUtil.CLIENT_PAGE_SIZE;
        
        try {
            int totalVideos = videoDAO.count();
            int totalPages = PaginationUtil.getTotalPages(totalVideos, pageSize);
            
            if (page < 1) page = 1;
            if (page > totalPages && totalPages > 0) page = totalPages;
            
            int offset = PaginationUtil.getOffset(page, pageSize);
            List<Video> videos = videoDAO.findAll(offset, pageSize);
            
            req.setAttribute("videos", videos);
            req.setAttribute("currentPage", page);
            req.setAttribute("totalPages", totalPages);
            req.setAttribute("totalVideos", totalVideos);
            req.setAttribute("pageSize", pageSize);
            
            req.getRequestDispatcher("/WEB-INF/views/client/home.jsp").forward(req, resp);
            
        } catch (SQLException e) {
            e.printStackTrace();
            req.setAttribute("error", "Không thể tải danh sách video");
            req.getRequestDispatcher("/WEB-INF/views/client/home.jsp").forward(req, resp);
        }
    }
}