package com.oe.entertainment.entity;

import java.util.Date;

public class User {
    private String id;
    private String password;
    private String email;
    private String fullname;
    private boolean isAdmin;
    private Date createdAt;
    private Date updatedAt;
    
    public User() {}
    
    public User(String id, String password, String email, String fullname) {
        this.id = id;
        this.password = password;
        this.email = email;
        this.fullname = fullname;
        this.isAdmin = false;
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getFullname() { return fullname; }
    public void setFullname(String fullname) { this.fullname = fullname; }
    public boolean isAdmin() { return isAdmin; }
    public void setAdmin(boolean admin) { isAdmin = admin; }
    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }
    public Date getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Date updatedAt) { this.updatedAt = updatedAt; }
}