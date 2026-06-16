package com.oe.entertainment.servlet.client;

import com.oe.entertainment.dao.FavoriteDAO;
import com.oe.entertainment.dao.VideoDAO;
import com.oe.entertainment.entity.Favorite;
import com.oe.entertainment.entity.User;
import com.oe.entertainment.entity.Video;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/favorites")
public class FavoriteServlet extends HttpServlet {
    
    private FavoriteDAO favoriteDAO = new FavoriteDAO();
    private VideoDAO videoDAO = new VideoDAO();
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");
        
        try {
            List<Favorite> favorites = favoriteDAO.findByUserId(user.getId());
            List<Video> favoriteVideos = new ArrayList<>();
            
            for (Favorite fav : favorites) {
                Video video = videoDAO.findById(fav.getVideoId());
                if (video != null && video.isActive()) {
                    favoriteVideos.add(video);
                }
            }
            
            req.setAttribute("favoriteVideos", favoriteVideos);
            req.getRequestDispatcher("/WEB-INF/views/client/favorites.jsp").forward(req, resp);
            
        } catch (SQLException e) {
            e.printStackTrace();
            req.setAttribute("error", "Không thể tải danh sách yêu thích");
            req.getRequestDispatcher("/WEB-INF/views/client/favorites.jsp").forward(req, resp);
        }
    }
}