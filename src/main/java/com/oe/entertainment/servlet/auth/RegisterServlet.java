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

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    
    private UserDAO userDAO = new UserDAO();
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/client/register.jsp").forward(req, resp);
    }
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = ValidationUtil.sanitize(req.getParameter("username"));
        String password = req.getParameter("password");
        String fullname = ValidationUtil.sanitize(req.getParameter("fullname"));
        String email = ValidationUtil.sanitize(req.getParameter("email"));
        
        // Validations
        if (!ValidationUtil.isValidUsername(username)) {
            req.setAttribute("error", "Tên đăng nhập phải có ít nhất 3 ký tự (chữ, số, _)");
            req.getRequestDispatcher("/WEB-INF/views/client/register.jsp").forward(req, resp);
            return;
        }
        
        if (!ValidationUtil.isValidPassword(password)) {
            req.setAttribute("error", "Mật khẩu phải có ít nhất 6 ký tự");
            req.getRequestDispatcher("/WEB-INF/views/client/register.jsp").forward(req, resp);
            return;
        }
        
        if (!ValidationUtil.isValidEmail(email)) {
            req.setAttribute("error", "Email không hợp lệ");
            req.getRequestDispatcher("/WEB-INF/views/client/register.jsp").forward(req, resp);
            return;
        }
        
        if (!ValidationUtil.isNotEmpty(fullname)) {
            req.setAttribute("error", "Vui lòng nhập họ tên");
            req.getRequestDispatcher("/WEB-INF/views/client/register.jsp").forward(req, resp);
            return;
        }
        
        try {
            if (userDAO.findById(username) != null) {
                req.setAttribute("error", "Tên đăng nhập đã tồn tại");
                req.getRequestDispatcher("/WEB-INF/views/client/register.jsp").forward(req, resp);
                return;
            }
            
            if (userDAO.findByEmail(email) != null) {
                req.setAttribute("error", "Email đã được sử dụng");
                req.getRequestDispatcher("/WEB-INF/views/client/register.jsp").forward(req, resp);
                return;
            }
            
            User user = new User();
            user.setId(username);
            user.setPassword(password);
            user.setFullname(fullname);
            user.setEmail(email);
            user.setAdmin(false);
            
            userDAO.insert(user);
            
            try {
                EmailUtil.sendWelcomeEmail(email, fullname);
            } catch (Exception e) {
                e.printStackTrace();
            }
            
            req.setAttribute("success", "Đăng ký thành công! Vui lòng đăng nhập.");
            req.getRequestDispatcher("/WEB-INF/views/client/login.jsp").forward(req, resp);
            
        } catch (SQLException e) {
            e.printStackTrace();
            req.setAttribute("error", "Đã xảy ra lỗi, vui lòng thử lại sau");
            req.getRequestDispatcher("/WEB-INF/views/client/register.jsp").forward(req, resp);
        }
    }
}