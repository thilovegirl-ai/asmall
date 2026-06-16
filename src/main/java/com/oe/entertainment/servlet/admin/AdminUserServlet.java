package com.oe.entertainment.servlet.admin;

import com.oe.entertainment.dao.UserDAO;
import com.oe.entertainment.entity.User;
import com.oe.entertainment.util.PaginationUtil;
import com.oe.entertainment.util.ValidationUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/admin/users")
public class AdminUserServlet extends HttpServlet {
    
    private UserDAO userDAO = new UserDAO();
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int page = PaginationUtil.getPageFromRequest(req.getParameter("page"));
        int pageSize = PaginationUtil.ADMIN_PAGE_SIZE;
        String action = req.getParameter("action");
        String id = req.getParameter("id");
        
        try {
            int totalUsers = userDAO.count();
            int totalPages = PaginationUtil.getTotalPages(totalUsers, pageSize);
            
            if (page < 1) page = 1;
            if (page > totalPages && totalPages > 0) page = totalPages;
            
            int offset = PaginationUtil.getOffset(page, pageSize);
            List<User> users = userDAO.findAll(offset, pageSize);
            
            req.setAttribute("users", users);
            req.setAttribute("currentPage", page);
            req.setAttribute("totalPages", totalPages);
            req.setAttribute("totalUsers", totalUsers);
            
            if ("edit".equals(action) && id != null) {
                User user = userDAO.findById(id);
                if (user != null) {
                    req.setAttribute("editUser", user);
                }
            }
            
            req.getRequestDispatcher("/WEB-INF/views/admin/user-management.jsp").forward(req, resp);
            
        } catch (SQLException e) {
            e.printStackTrace();
            req.setAttribute("error", "Không thể tải danh sách người dùng");
            req.getRequestDispatcher("/WEB-INF/views/admin/user-management.jsp").forward(req, resp);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        
        try {
            if ("update".equals(action)) {
                handleUpdate(req);
            } else if ("delete".equals(action)) {
                handleDelete(req);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            req.setAttribute("error", "Đã xảy ra lỗi: " + e.getMessage());
        }
        
        resp.sendRedirect(req.getContextPath() + "/admin/users");
    }
    
    private void handleUpdate(HttpServletRequest req) throws SQLException {
        String id = ValidationUtil.sanitize(req.getParameter("id"));
        String password = req.getParameter("password");
        String fullname = ValidationUtil.sanitize(req.getParameter("fullname"));
        String email = ValidationUtil.sanitize(req.getParameter("email"));
        String isAdmin = req.getParameter("isAdmin");
        
        if (!ValidationUtil.isNotEmpty(id) || !ValidationUtil.isNotEmpty(fullname) || !ValidationUtil.isValidEmail(email)) {
            throw new SQLException("Vui lòng nhập đầy đủ thông tin hợp lệ");
        }
        
        User user = userDAO.findById(id);
        if (user == null) {
            throw new SQLException("Người dùng không tồn tại");
        }
        
        if (ValidationUtil.isNotEmpty(password)) {
            user.setPassword(password);
        }
        user.setFullname(fullname);
        user.setEmail(email);
        user.setAdmin("on".equals(isAdmin));
        
        userDAO.update(user);
    }
    
    private void handleDelete(HttpServletRequest req) throws SQLException {
        String id = req.getParameter("id");
        if (id != null) {
            User user = userDAO.findById(id);
            if (user != null && user.isAdmin()) {
                throw new SQLException("Không thể xóa tài khoản admin");
            }
            userDAO.delete(id);
        }
    }
}