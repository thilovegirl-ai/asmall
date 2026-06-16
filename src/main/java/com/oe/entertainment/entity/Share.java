package com.oe.entertainment.entity;

import java.util.Date;

public class Share {
    private int id;
    private String userId;
    private String videoId;
    private String emails;
    private Date shareDate;
    
    public Share() {}
    
    public Share(String userId, String videoId, String emails) {
        this.userId = userId;
        this.videoId = videoId;
        this.emails = emails;
    }
    
    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    public String getVideoId() { return videoId; }
    public void setVideoId(String videoId) { this.videoId = videoId; }
    public String getEmails() { return emails; }
    public void setEmails(String emails) { this.emails = emails; }
    public Date getShareDate() { return shareDate; }
    public void setShareDate(Date shareDate) { this.shareDate = shareDate; }
}