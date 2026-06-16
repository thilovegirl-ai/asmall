package com.oe.entertainment.entity;

import java.util.Date;

public class Video {
    private String id;
    private String title;
    private String poster;
    private String description;
    private int views;
    private boolean isActive;
    private Date createdAt;
    private Date updatedAt;
    
    public Video() {}
    
    public Video(String id, String title, String poster, String description) {
        this.id = id;
        this.title = title;
        this.poster = poster;
        this.description = description;
        this.isActive = true;
        this.views = 0;
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getPoster() { return poster; }
    public void setPoster(String poster) { this.poster = poster; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public int getViews() { return views; }
    public void setViews(int views) { this.views = views; }
    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }
    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }
    public Date getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Date updatedAt) { this.updatedAt = updatedAt; }
}