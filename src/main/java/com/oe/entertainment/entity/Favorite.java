package com.oe.entertainment.entity;

import java.util.Date;

public class Favorite {
    private int id;
    private String userId;
    private String videoId;
    private Date likeDate;
    
    public Favorite() {}
    
    public Favorite(String userId, String videoId) {
        this.userId = userId;
        this.videoId = videoId;
    }
    
    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    public String getVideoId() { return videoId; }
    public void setVideoId(String videoId) { this.videoId = videoId; }
    public Date getLikeDate() { return likeDate; }
    public void setLikeDate(Date likeDate) { this.likeDate = likeDate; }
}