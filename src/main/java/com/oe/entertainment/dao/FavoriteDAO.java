package com.oe.entertainment.dao;

import com.oe.entertainment.config.DatabaseConfig;
import com.oe.entertainment.entity.Favorite;
import com.oe.entertainment.entity.User;
import com.oe.entertainment.entity.Video;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FavoriteDAO {
    
    public void insert(Favorite favorite) throws SQLException {
        String sql = "INSERT INTO favorites (user_id, video_id) VALUES (?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, favorite.getUserId());
            stmt.setString(2, favorite.getVideoId());
            stmt.executeUpdate();
        }
    }
    
    public void delete(String userId, String videoId) throws SQLException {
        String sql = "DELETE FROM favorites WHERE user_id = ? AND video_id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, userId);
            stmt.setString(2, videoId);
            stmt.executeUpdate();
        }
    }
    
    public boolean exists(String userId, String videoId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM favorites WHERE user_id = ? AND video_id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, userId);
            stmt.setString(2, videoId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        }
        return false;
    }
    
    public List<Favorite> findByUserId(String userId) throws SQLException {
        List<Favorite> favorites = new ArrayList<>();
        String sql = "SELECT * FROM favorites WHERE user_id = ? ORDER BY like_date DESC";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, userId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                favorites.add(mapRowToFavorite(rs));
            }
        }
        return favorites;
    }
    
    public List<Favorite> findByVideoId(String videoId) throws SQLException {
        List<Favorite> favorites = new ArrayList<>();
        String sql = "SELECT * FROM favorites WHERE video_id = ? ORDER BY like_date DESC";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, videoId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                favorites.add(mapRowToFavorite(rs));
            }
        }
        return favorites;
    }
    
    public List<Favorite> findFavoritesWithUserAndVideo(int offset, int limit) throws SQLException {
        List<Favorite> favorites = new ArrayList<>();
        String sql = "SELECT f.*, u.id as user_id, u.fullname as user_fullname, u.email as user_email, " +
                     "v.id as video_id, v.title as video_title " +
                     "FROM favorites f " +
                     "JOIN users u ON f.user_id = u.id " +
                     "JOIN videos v ON f.video_id = v.id " +
                     "ORDER BY f.like_date DESC " +
                     "OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, offset);
            stmt.setInt(2, limit);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                favorites.add(mapRowToFavoriteWithDetails(rs));
            }
        }
        return favorites;
    }
    
    public List<Favorite> findFavoritesByVideoIdWithUser(String videoId) throws SQLException {
        List<Favorite> favorites = new ArrayList<>();
        String sql = "SELECT f.*, u.id as user_id, u.fullname as user_fullname, u.email as user_email " +
                     "FROM favorites f " +
                     "JOIN users u ON f.user_id = u.id " +
                     "WHERE f.video_id = ? " +
                     "ORDER BY f.like_date DESC";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, videoId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                favorites.add(mapRowToFavoriteWithUser(rs));
            }
        }
        return favorites;
    }
    
    public int countFavoritesByVideo(String videoId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM favorites WHERE video_id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, videoId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        return 0;
    }
    
    public int countAll() throws SQLException {
        String sql = "SELECT COUNT(*) FROM favorites";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        return 0;
    }
    
    public List<Object[]> getFavoriteStatistics() throws SQLException {
        List<Object[]> stats = new ArrayList<>();
        String sql = "SELECT v.id, v.title, COUNT(f.id) as favorite_count, " +
                     "MIN(f.like_date) as oldest_date, MAX(f.like_date) as latest_date " +
                     "FROM videos v " +
                     "LEFT JOIN favorites f ON v.id = f.video_id " +
                     "GROUP BY v.id, v.title " +
                     "ORDER BY favorite_count DESC";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Object[] row = new Object[5];
                row[0] = rs.getString("id");
                row[1] = rs.getString("title");
                row[2] = rs.getInt("favorite_count");
                row[3] = rs.getTimestamp("oldest_date");
                row[4] = rs.getTimestamp("latest_date");
                stats.add(row);
            }
        }
        return stats;
    }
    
    private Favorite mapRowToFavorite(ResultSet rs) throws SQLException {
        Favorite favorite = new Favorite();
        favorite.setId(rs.getInt("id"));
        favorite.setUserId(rs.getString("user_id"));
        favorite.setVideoId(rs.getString("video_id"));
        favorite.setLikeDate(rs.getTimestamp("like_date"));
        return favorite;
    }
    
    private Favorite mapRowToFavoriteWithDetails(ResultSet rs) throws SQLException {
        Favorite favorite = new Favorite();
        favorite.setId(rs.getInt("id"));
        favorite.setUserId(rs.getString("user_id"));
        favorite.setVideoId(rs.getString("video_id"));
        favorite.setLikeDate(rs.getTimestamp("like_date"));
        return favorite;
    }
    
    private Favorite mapRowToFavoriteWithUser(ResultSet rs) throws SQLException {
        Favorite favorite = new Favorite();
        favorite.setId(rs.getInt("id"));
        favorite.setUserId(rs.getString("user_id"));
        favorite.setVideoId(rs.getString("video_id"));
        favorite.setLikeDate(rs.getTimestamp("like_date"));
        return favorite;
    }
}