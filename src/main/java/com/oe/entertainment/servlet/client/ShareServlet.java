package com.oe.entertainment.servlet.client;

import com.oe.entertainment.dao.ShareDAO;
import com.oe.entertainment.dao.VideoDAO;
import com.oe.entertainment.entity.Share;
import com.oe.entertainment.entity.User;
import com.oe.entertainment.entity.Video;
import com.oe.entertainment.util.EmailUtil;
import com.oe.entertainment.util.ValidationUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/share")
public class ShareServlet extends HttpServlet {
    
    private ShareDAO shareDAO = new ShareDAO();
    private VideoDAO videoDAO = new VideoDAO();
    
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
            
            req.setAttribute("video", video);
            req.getRequestDispatcher("/WEB-INF/views/client/share.jsp").forward(req, resp);
            
        } catch (SQLException e) {
            e.printStackTrace();
            req.setAttribute("error", "Không thể tải thông tin video");
            req.getRequestDispatcher("/WEB-INF/views/client/share.jsp").forward(req, resp);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");
        String videoId = req.getParameter("videoId");
        String emails = req.getParameter("emails");
        
        if (videoId == null || videoId.isEmpty() || !ValidationUtil.isNotEmpty(emails)) {
            req.setAttribute("error", "Vui lòng nhập email");
            req.getRequestDispatcher("/WEB-INF/views/client/share.jsp").forward(req, resp);
            return;
        }
        
        try {
            Video video = videoDAO.findById(videoId);
            if (video == null || !video.isActive()) {
                req.setAttribute("error", "Video không tồn tại");
                req.getRequestDispatcher("/WEB-INF/views/client/share.jsp").forward(req, resp);
                return;
            }
            
            // Parse emails
            String[] emailList = emails.split("[,;]\\s*");
            StringBuilder invalidEmails = new StringBuilder();
            StringBuilder validEmails = new StringBuilder();
            
            for (String email : emailList) {
                email = email.trim();
                if (ValidationUtil.isValidEmail(email)) {
                    if (validEmails.length() > 0) validEmails.append(",");
                    validEmails.append(email);
                    
                    // Send email
                    try {
                        String videoUrl = req.getRequestURL().toString().replace("/share", "/detail?id=" + videoId);
                        EmailUtil.sendShareVideoEmail(email, user.getFullname(), video.getTitle(), videoUrl);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else {
                    if (invalidEmails.length() > 0) invalidEmails.append(", ");
                    invalidEmails.append(email);
                }
            }
            
            // Save share record
            if (validEmails.length() > 0) {
                Share share = new Share(user.getId(), videoId, validEmails.toString());
                shareDAO.insert(share);
            }
            
            if (invalidEmails.length() > 0) {
                req.setAttribute("warning", "Một số email không hợp lệ: " + invalidEmails);
            } else {
                req.setAttribute("success", "Đã gửi email chia sẻ thành công!");
            }
            
            req.setAttribute("video", video);
            req.getRequestDispatcher("/WEB-INF/views/client/share.jsp").forward(req, resp);
            
        } catch (SQLException e) {
            e.printStackTrace();
            req.setAttribute("error", "Đã xảy ra lỗi, vui lòng thử lại sau");
            req.getRequestDispatcher("/WEB-INF/views/client/share.jsp").forward(req, resp);
        }
    }
}