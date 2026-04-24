package com.example.java_dz;

public class User {
    private int id;
    private String name;
    private int avatarRes;
    private boolean isOnline;

    public User(int id, String name, int avatarRes, boolean isOnline) {
        this.id = id;
        this.name = name;
        this.avatarRes = avatarRes;
        this.isOnline = isOnline;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAvatarRes() {
        return avatarRes;
    }

    public boolean isOnline() {
        return isOnline;
    }
}