package com.oe.entertainment.servlet.client;

import com.oe.entertainment.dao.FavoriteDAO;
import com.oe.entertainment.dao.VideoDAO;
import com.oe.entertainment.entity.User;
import com.oe.entertainment.entity.Video;
import com.oe.entertainment.util.CookieUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@WebServlet("/detail")
public class VideoDetailServlet extends HttpServlet {
    
    private VideoDAO videoDAO = new VideoDAO();
    private FavoriteDAO favoriteDAO = new FavoriteDAO();
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String videoId = req.getParameter("id");
        
        if (videoId == null || videoId.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/home");
            return;
        }
        
        try {
            Video video = videoDAO.findById(videoId);
            if (video == null || !video.isActive()) {
                resp.sendRedirect(req.getContextPath() + "/home");
                return;
            }
            
            // Increment views
            videoDAO.incrementViews(videoId);
            video.setViews(video.getViews() + 1);
            
            // Check if user liked this video
            HttpSession session = req.getSession(false);
            if (session != null) {
                User user = (User) session.getAttribute("user");
                if (user != null) {
                    boolean isLiked = favoriteDAO.exists(user.getId(), videoId);
                    req.setAttribute("isLiked", isLiked);
                }
            }
            
            // Get watched videos from cookie
            List<String> watchedIds = getWatchedVideosFromCookie(req);
            if (!watchedIds.contains(videoId)) {
                watchedIds.add(videoId);
                while (watchedIds.size() > 10) {
                    watchedIds.remove(0);
                }
                CookieUtil.setWatchedVideos(resp, String.join(",", watchedIds));
            }
            
            // Get watched videos details
            List<Video> watchedVideos = new ArrayList<>();
            for (String id : watchedIds) {
                if (!id.equals(videoId)) {
                    Video watched = videoDAO.findById(id);
                    if (watched != null && watched.isActive()) {
                        watchedVideos.add(watched);
                    }
                }
            }
            
            req.setAttribute("video", video);
            req.setAttribute("watchedVideos", watchedVideos);
            
            req.getRequestDispatcher("/WEB-INF/views/client/detail.jsp").forward(req, resp);
            
        } catch (SQLException e) {
            e.printStackTrace();
            req.setAttribute("error", "Không thể tải thông tin video");
            req.getRequestDispatcher("/WEB-INF/views/client/detail.jsp").forward(req, resp);
        }
    }
    
    private List<String> getWatchedVideosFromCookie(HttpServletRequest req) {
        String watched = CookieUtil.getWatchedVideos(req);
        if (watched == null || watched.isEmpty()) {
            return new ArrayList<>();
        }
        return new ArrayList<>(Arrays.asList(watched.split(",")));
    }
}