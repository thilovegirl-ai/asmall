package com.oe.entertainment.servlet.client;

import com.oe.entertainment.dao.FavoriteDAO;
import com.oe.entertainment.entity.Favorite;
import com.oe.entertainment.entity.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/like")
public class LikeServlet extends HttpServlet {
    
    private FavoriteDAO favoriteDAO = new FavoriteDAO();
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");
        String videoId = req.getParameter("videoId");
        String action = req.getParameter("action");
        
        if (videoId == null || videoId.isEmpty()) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing video ID");
            return;
        }
        
        try {
            if ("like".equals(action)) {
                if (!favoriteDAO.exists(user.getId(), videoId)) {
                    Favorite favorite = new Favorite(user.getId(), videoId);
                    favoriteDAO.insert(favorite);
                }
            } else if ("unlike".equals(action)) {
                favoriteDAO.delete(user.getId(), videoId);
            }
            
            resp.setContentType("application/json");
            resp.getWriter().write("{\"success\":true}");
            
        } catch (SQLException e) {
            e.printStackTrace();
            resp.setContentType("application/json");
            resp.getWriter().write("{\"success\":false, \"error\":\"" + e.getMessage() + "\"}");
        }
    }
}