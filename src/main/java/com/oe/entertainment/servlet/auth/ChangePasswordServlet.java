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

@WebServlet("/change-password")
public class ChangePasswordServlet extends HttpServlet {
    
    private UserDAO userDAO = new UserDAO();
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/client/change-password.jsp").forward(req, resp);
    }
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User currentUser = (User) session.getAttribute("user");
        
        String currentPassword = req.getParameter("currentPassword");
        String newPassword = req.getParameter("newPassword");
        String confirmPassword = req.getParameter("confirmPassword");
        
        // Validations
        if (!ValidationUtil.isValidPassword(currentPassword) || 
            !ValidationUtil.isValidPassword(newPassword) ||
            !ValidationUtil.isValidPassword(confirmPassword)) {
            req.setAttribute("error", "Mật khẩu phải có ít nhất 6 ký tự");
            req.getRequestDispatcher("/WEB-INF/views/client/change-password.jsp").forward(req, resp);
            return;
        }
        
        if (!currentUser.getPassword().equals(currentPassword)) {
            req.setAttribute("error", "Mật khẩu hiện tại không đúng");
            req.getRequestDispatcher("/WEB-INF/views/client/change-password.jsp").forward(req, resp);
            return;
        }
        
        if (!newPassword.equals(confirmPassword)) {
            req.setAttribute("error", "Mật khẩu mới không khớp");
            req.getRequestDispatcher("/WEB-INF/views/client/change-password.jsp").forward(req, resp);
            return;
        }
        
        if (newPassword.equals(currentPassword)) {
            req.setAttribute("error", "Mật khẩu mới phải khác mật khẩu cũ");
            req.getRequestDispatcher("/WEB-INF/views/client/change-password.jsp").forward(req, resp);
            return;
        }
        
        try {
            currentUser.setPassword(newPassword);
            userDAO.update(currentUser);
            session.setAttribute("user", currentUser);
            
            req.setAttribute("success", "Đổi mật khẩu thành công!");
            req.getRequestDispatcher("/WEB-INF/views/client/change-password.jsp").forward(req, resp);
            
        } catch (SQLException e) {
            e.printStackTrace();
            req.setAttribute("error", "Đã xảy ra lỗi, vui lòng thử lại sau");
            req.getRequestDispatcher("/WEB-INF/views/client/change-password.jsp").forward(req, resp);
        }
    }
}