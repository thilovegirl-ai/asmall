package com.oe.entertainment.util;

import com.oe.entertainment.config.EmailConfig;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.util.Properties;

public class EmailUtil {
    
    public static void sendEmail(String to, String subject, String body) throws MessagingException {
        Properties props = new Properties();
        props.put("mail.smtp.host", EmailConfig.SMTP_HOST);
        props.put("mail.smtp.port", EmailConfig.SMTP_PORT);
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.ssl.trust", EmailConfig.SMTP_HOST);
        
        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(EmailConfig.EMAIL_USER, EmailConfig.EMAIL_PASSWORD);
            }
        });
        
        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(EmailConfig.EMAIL_USER));
        message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
        message.setSubject(subject);
        message.setText(body);
        
        Transport.send(message);
    }
    
    public static void sendWelcomeEmail(String to, String username) throws MessagingException {
        String subject = "🎉 Chào mừng bạn đến với OE Entertainment!";
        String body = String.format(
            "Xin chào %s,\n\n" +
            "Cảm ơn bạn đã đăng ký tài khoản tại OE Entertainment.\n" +
            "Bạn có thể đăng nhập và bắt đầu thưởng thức các tiểu phẩm hài hước ngay hôm nay!\n\n" +
            "🔗 Đăng nhập tại: %s/login\n\n" +
            "Trân trọng,\n" +
            "Đội ngũ OE Entertainment",
            username, EmailConfig.BASE_URL
        );
        sendEmail(to, subject, body);
    }
    
    public static void sendPasswordRetrieval(String to, String username, String password) throws MessagingException {
        String subject = "🔑 Lấy lại mật khẩu OE Entertainment";
        String body = String.format(
            "Xin chào %s,\n\n" +
            "Mật khẩu của bạn là: %s\n\n" +
            "Vui lòng đăng nhập và đổi mật khẩu để bảo mật.\n\n" +
            "🔗 Đăng nhập tại: %s/login\n\n" +
            "Trân trọng,\n" +
            "Đội ngũ OE Entertainment",
            username, password, EmailConfig.BASE_URL
        );
        sendEmail(to, subject, body);
    }
    
    public static void sendShareVideoEmail(String to, String senderName, String videoTitle, String videoUrl) throws MessagingException {
        String subject = "📤 " + senderName + " đã chia sẻ video với bạn!";
        String body = String.format(
            "Xin chào,\n\n" +
            "%s đã chia sẻ video \"%s\" với bạn.\n" +
            "🎬 Xem tại: %s\n\n" +
            "Thưởng thức nhé!\n" +
            "OE Entertainment",
            senderName, videoTitle, videoUrl
        );
        sendEmail(to, subject, body);
    }
}