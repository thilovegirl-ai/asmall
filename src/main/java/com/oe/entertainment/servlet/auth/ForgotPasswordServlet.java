package com.oe.entertainment.servlet.auth;

import com.oe.entertainment.dao.UserDAO;
import com.oe.entertainment.entity.User;
import com.oe.entertainment.util.EmailUtil;
import com.oe.entertainment.util.ValidationUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/forgot-password")
public class ForgotPasswordServlet extends HttpServlet {
    
    private UserDAO userDAO = new UserDAO();
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/client/forgot-password.jsp").forward(req, resp);
    }
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = ValidationUtil.sanitize(req.getParameter("username"));
        String email = ValidationUtil.sanitize(req.getParameter("email"));
        
        if (!ValidationUtil.isValidUsername(username) || !ValidationUtil.isValidEmail(email)) {
            req.setAttribute("error", "Vui lòng nhập đầy đủ thông tin");
            req.getRequestDispatcher("/WEB-INF/views/client/forgot-password.jsp").forward(req, resp);
            return;
        }
        
        try {
            User user = userDAO.findById(username);
            
            if (user == null || !user.getEmail().equals(email)) {
                req.setAttribute("error", "Thông tin không chính xác");
                req.getRequestDispatcher("/WEB-INF/views/client/forgot-password.jsp").forward(req, resp);
                return;
            }
            
            try {
                EmailUtil.sendPasswordRetrieval(email, username, user.getPassword());
                req.setAttribute("success", "Mật khẩu đã được gửi đến email của bạn");
            } catch (Exception e) {
                e.printStackTrace();
                req.setAttribute("error", "Không thể gửi email, vui lòng thử lại sau");
            }
            
            req.getRequestDispatcher("/WEB-INF/views/client/forgot-password.jsp").forward(req, resp);
            
        } catch (SQLException e) {
            e.printStackTrace();
            req.setAttribute("error", "Đã xảy ra lỗi, vui lòng thử lại sau");
            req.getRequestDispatcher("/WEB-INF/views/client/forgot-password.jsp").forward(req, resp);
        }
    }
}