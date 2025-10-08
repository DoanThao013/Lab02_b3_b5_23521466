package com.example.lab02_23521466;

public class Thumbnail {
    private String name;
    private int resId;

    public Thumbnail(String name, int resId) {
        this.name = name;
        this.resId = resId;
    }

    public String getName() { return name; }
    public int getResId() { return resId; }
}
