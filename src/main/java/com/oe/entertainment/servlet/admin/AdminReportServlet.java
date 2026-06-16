package com.oe.entertainment.servlet.admin;

import com.oe.entertainment.dao.FavoriteDAO;
import com.oe.entertainment.dao.ShareDAO;
import com.oe.entertainment.dao.VideoDAO;
import com.oe.entertainment.entity.Video;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/admin/reports")
public class AdminReportServlet extends HttpServlet {
    
    private FavoriteDAO favoriteDAO = new FavoriteDAO();
    private ShareDAO shareDAO = new ShareDAO();
    private VideoDAO videoDAO = new VideoDAO();
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String reportType = req.getParameter("type");
        String videoId = req.getParameter("videoId");
        
        try {
            // Get all videos for select boxes
            List<Video> allVideos = videoDAO.findAll(0, Integer.MAX_VALUE);
            req.setAttribute("allVideos", allVideos);
            
            // Statistics
            List<Object[]> favoriteStats = favoriteDAO.getFavoriteStatistics();
            req.setAttribute("favoriteStats", favoriteStats);
            
            // Favorite users by video
            if (videoId != null && !videoId.isEmpty()) {
                req.setAttribute("favoriteUsers", favoriteDAO.findFavoritesByVideoIdWithUser(videoId));
            }
            
            // Shares by video
            if (videoId != null && !videoId.isEmpty()) {
                req.setAttribute("shares", shareDAO.findSharesByVideoIdWithUser(videoId));
            }
            
            // Select video for filter
            if (videoId != null && !videoId.isEmpty()) {
                req.setAttribute("selectedVideoId", videoId);
            }
            
            req.getRequestDispatcher("/WEB-INF/views/admin/reports.jsp").forward(req, resp);
            
        } catch (SQLException e) {
            e.printStackTrace();
            req.setAttribute("error", "Không thể tải báo cáo");
            req.getRequestDispatcher("/WEB-INF/views/admin/reports.jsp").forward(req, resp);
        }
    }
}