package com.oe.entertainment.dao;

import com.oe.entertainment.config.DatabaseConfig;
import com.oe.entertainment.entity.Share;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ShareDAO {
    
    public void insert(Share share) throws SQLException {
        String sql = "INSERT INTO shares (user_id, video_id, emails) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, share.getUserId());
            stmt.setString(2, share.getVideoId());
            stmt.setString(3, share.getEmails());
            stmt.executeUpdate();
        }
    }
    
    public List<Share> findByUserId(String userId) throws SQLException {
        List<Share> shares = new ArrayList<>();
        String sql = "SELECT * FROM shares WHERE user_id = ? ORDER BY share_date DESC";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, userId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                shares.add(mapRowToShare(rs));
            }
        }
        return shares;
    }
    
    public List<Share> findByVideoId(String videoId) throws SQLException {
        List<Share> shares = new ArrayList<>();
        String sql = "SELECT * FROM shares WHERE video_id = ? ORDER BY share_date DESC";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, videoId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                shares.add(mapRowToShare(rs));
            }
        }
        return shares;
    }
    
    public List<Share> findSharesWithUserAndVideo(int offset, int limit) throws SQLException {
        List<Share> shares = new ArrayList<>();
        String sql = "SELECT s.*, u.id as user_id, u.fullname as user_fullname, u.email as user_email, " +
                     "v.id as video_id, v.title as video_title " +
                     "FROM shares s " +
                     "JOIN users u ON s.user_id = u.id " +
                     "JOIN videos v ON s.video_id = v.id " +
                     "ORDER BY s.share_date DESC " +
                     "OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, offset);
            stmt.setInt(2, limit);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                shares.add(mapRowToShareWithDetails(rs));
            }
        }
        return shares;
    }
    
    public List<Share> findSharesByVideoIdWithUser(String videoId) throws SQLException {
        List<Share> shares = new ArrayList<>();
        String sql = "SELECT s.*, u.id as user_id, u.fullname as user_fullname, u.email as user_email " +
                     "FROM shares s " +
                     "JOIN users u ON s.user_id = u.id " +
                     "WHERE s.video_id = ? " +
                     "ORDER BY s.share_date DESC";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, videoId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                shares.add(mapRowToShareWithUser(rs));
            }
        }
        return shares;
    }
    
    public int countAll() throws SQLException {
        String sql = "SELECT COUNT(*) FROM shares";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        return 0;
    }
    
    private Share mapRowToShare(ResultSet rs) throws SQLException {
        Share share = new Share();
        share.setId(rs.getInt("id"));
        share.setUserId(rs.getString("user_id"));
        share.setVideoId(rs.getString("video_id"));
        share.setEmails(rs.getString("emails"));
        share.setShareDate(rs.getTimestamp("share_date"));
        return share;
    }
    
    private Share mapRowToShareWithDetails(ResultSet rs) throws SQLException {
        Share share = new Share();
        share.setId(rs.getInt("id"));
        share.setUserId(rs.getString("user_id"));
        share.setVideoId(rs.getString("video_id"));
        share.setEmails(rs.getString("emails"));
        share.setShareDate(rs.getTimestamp("share_date"));
        return share;
    }
    
    private Share mapRowToShareWithUser(ResultSet rs) throws SQLException {
        Share share = new Share();
        share.setId(rs.getInt("id"));
        share.setUserId(rs.getString("user_id"));
        share.setVideoId(rs.getString("video_id"));
        share.setEmails(rs.getString("emails"));
        share.setShareDate(rs.getTimestamp("share_date"));
        return share;
    }
}