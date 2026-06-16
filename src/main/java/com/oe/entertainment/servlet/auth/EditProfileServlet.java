package com.oe.entertainment.servlet.auth;

import com.oe.entertainment.dao.UserDAO;
import com.oe.entertainment.entity.User;
import com.oe.entertainment.util.ValidationUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/edit-profile")
public class EditProfileServlet extends HttpServlet {
    
    private UserDAO userDAO = new UserDAO();
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/client/edit-profile.jsp").forward(req, resp);
    }
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User currentUser = (User) session.getAttribute("user");
        
        String fullname = ValidationUtil.sanitize(req.getParameter("fullname"));
        String email = ValidationUtil.sanitize(req.getParameter("email"));
        
        if (!ValidationUtil.isValidEmail(email)) {
            req.setAttribute("error", "Email không hợp lệ");
            req.getRequestDispatcher("/WEB-INF/views/client/edit-profile.jsp").forward(req, resp);
            return;
        }
        
        if (!ValidationUtil.isNotEmpty(fullname)) {
            req.setAttribute("error", "Vui lòng nhập họ tên");
            req.getRequestDispatcher("/WEB-INF/views/client/edit-profile.jsp").forward(req, resp);
            return;
        }
        
        try {
            User existingUser = userDAO.findByEmail(email);
            if (existingUser != null && !existingUser.getId().equals(currentUser.getId())) {
                req.setAttribute("error", "Email đã được sử dụng bởi tài khoản khác");
                req.getRequestDispatcher("/WEB-INF/views/client/edit-profile.jsp").forward(req, resp);
                return;
            }
            
            currentUser.setFullname(fullname);
            currentUser.setEmail(email);
            userDAO.update(currentUser);
            session.setAttribute("user", currentUser);
            
            req.setAttribute("success", "Cập nhật thông tin thành công!");
            req.getRequestDispatcher("/WEB-INF/views/client/edit-profile.jsp").forward(req, resp);
            
        } catch (SQLException e) {
            e.printStackTrace();
            req.setAttribute("error", "Đã xảy ra lỗi, vui lòng thử lại sau");
            req.getRequestDispatcher("/WEB-INF/views/client/edit-profile.jsp").forward(req, resp);
        }
    }
}