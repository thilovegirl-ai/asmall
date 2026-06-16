package com.oe.entertainment.servlet.auth;

import com.oe.entertainment.dao.UserDAO;
import com.oe.entertainment.entity.User;
import com.oe.entertainment.util.CookieUtil;
import com.oe.entertainment.util.ValidationUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    
    private UserDAO userDAO = new UserDAO();
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (req.getSession().getAttribute("user") != null) {
            resp.sendRedirect(req.getContextPath() + "/home");
            return;
        }
        
        String username = CookieUtil.getCookieValue(req, "username");
        String password = CookieUtil.getCookieValue(req, "password");
        
        if (username != null && password != null) {
            try {
                User user = userDAO.findByUsernameAndPassword(username, password);
                if (user != null) {
                    req.getSession().setAttribute("user", user);
                    resp.sendRedirect(req.getContextPath() + "/home");
                    return;
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        req.getRequestDispatcher("/WEB-INF/views/client/login.jsp").forward(req, resp);
    }
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String remember = req.getParameter("remember");
        
        if (!ValidationUtil.isValidUsername(username) || !ValidationUtil.isValidPassword(password)) {
            req.setAttribute("error", "Vui lòng nhập đầy đủ thông tin");
            req.getRequestDispatcher("/WEB-INF/views/client/login.jsp").forward(req, resp);
            return;
        }
        
        try {
            User user = userDAO.findByUsernameAndPassword(username, password);
            
            if (user == null) {
                req.setAttribute("error", "Tên đăng nhập hoặc mật khẩu không đúng");
                req.getRequestDispatcher("/WEB-INF/views/client/login.jsp").forward(req, resp);
                return;
            }
            
            HttpSession session = req.getSession();
            session.setAttribute("user", user);
            
            if ("on".equals(remember)) {
                CookieUtil.setCookie(resp, "username", username, 7 * 24 * 60 * 60);
                CookieUtil.setCookie(resp, "password", password, 7 * 24 * 60 * 60);
            } else {
                CookieUtil.deleteCookie(resp, "username");
                CookieUtil.deleteCookie(resp, "password");
            }
            
            String redirectUrl = (String) session.getAttribute("redirectUrl");
            if (redirectUrl != null) {
                session.removeAttribute("redirectUrl");
                resp.sendRedirect(redirectUrl);
            } else {
                resp.sendRedirect(req.getContextPath() + "/home");
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
            req.setAttribute("error", "Đã xảy ra lỗi, vui lòng thử lại sau");
            req.getRequestDispatcher("/WEB-INF/views/client/login.jsp").forward(req, resp);
        }
    }
}