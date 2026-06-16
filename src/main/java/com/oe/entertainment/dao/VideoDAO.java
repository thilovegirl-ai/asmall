package com.oe.entertainment.dao;

import com.oe.entertainment.config.DatabaseConfig;
import com.oe.entertainment.entity.Video;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VideoDAO {
    
    public Video findById(String id) throws SQLException {
        String sql = "SELECT * FROM videos WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapRowToVideo(rs);
            }
        }
        return null;
    }
    
    public List<Video> findTopViewed(int limit) throws SQLException {
        List<Video> videos = new ArrayList<>();
        String sql = "SELECT * FROM videos WHERE is_active = 1 ORDER BY views DESC OFFSET 0 ROWS FETCH NEXT ? ROWS ONLY";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, limit);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                videos.add(mapRowToVideo(rs));
            }
        }
        return videos;
    }
    
    public List<Video> findAll(int offset, int limit) throws SQLException {
        List<Video> videos = new ArrayList<>();
        String sql = "SELECT * FROM videos WHERE is_active = 1 ORDER BY views DESC OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, offset);
            stmt.setInt(2, limit);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                videos.add(mapRowToVideo(rs));
            }
        }
        return videos;
    }
    
    public List<Video> findAllAdmin(int offset, int limit) throws SQLException {
        List<Video> videos = new ArrayList<>();
        String sql = "SELECT * FROM videos ORDER BY created_at DESC OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, offset);
            stmt.setInt(2, limit);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                videos.add(mapRowToVideo(rs));
            }
        }
        return videos;
    }
    
    public List<Video> findAllByIds(List<String> ids) throws SQLException {
        if (ids == null || ids.isEmpty()) {
            return new ArrayList<>();
        }
        
        List<Video> videos = new ArrayList<>();
        String placeholders = String.join(",", ids.stream().map(id -> "?").toArray(String[]::new));
        String sql = "SELECT * FROM videos WHERE id IN (" + placeholders + ") AND is_active = 1";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            for (int i = 0; i < ids.size(); i++) {
                stmt.setString(i + 1, ids.get(i));
            }
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                videos.add(mapRowToVideo(rs));
            }
        }
        return videos;
    }
    
    public int count() throws SQLException {
        String sql = "SELECT COUNT(*) FROM videos WHERE is_active = 1";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        return 0;
    }
    
    public int countAll() throws SQLException {
        String sql = "SELECT COUNT(*) FROM videos";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        return 0;
    }
    
    public void insert(Video video) throws SQLException {
        String sql = "INSERT INTO videos (id, title, poster, description, is_active) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, video.getId());
            stmt.setString(2, video.getTitle());
            stmt.setString(3, video.getPoster());
            stmt.setString(4, video.getDescription());
            stmt.setBoolean(5, video.isActive());
            stmt.executeUpdate();
        }
    }
    
    public void update(Video video) throws SQLException {
        String sql = "UPDATE videos SET title = ?, poster = ?, description = ?, views = ?, is_active = ?, updated_at = GETDATE() WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, video.getTitle());
            stmt.setString(2, video.getPoster());
            stmt.setString(3, video.getDescription());
            stmt.setInt(4, video.getViews());
            stmt.setBoolean(5, video.isActive());
            stmt.setString(6, video.getId());
            stmt.executeUpdate();
        }
    }
    
    public void delete(String id) throws SQLException {
        String sql = "DELETE FROM videos WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, id);
            stmt.executeUpdate();
        }
    }
    
    public void incrementViews(String videoId) throws SQLException {
        String sql = "UPDATE videos SET views = views + 1 WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, videoId);
            stmt.executeUpdate();
        }
    }
    
    private Video mapRowToVideo(ResultSet rs) throws SQLException {
        Video video = new Video();
        video.setId(rs.getString("id"));
        video.setTitle(rs.getString("title"));
        video.setPoster(rs.getString("poster"));
        video.setDescription(rs.getString("description"));
        video.setViews(rs.getInt("views"));
        video.setActive(rs.getBoolean("is_active"));
        video.setCreatedAt(rs.getTimestamp("created_at"));
        video.setUpdatedAt(rs.getTimestamp("updated_at"));
        return video;
    }
}