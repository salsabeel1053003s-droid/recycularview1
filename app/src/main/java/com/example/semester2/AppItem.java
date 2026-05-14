package com.example.semester2;

public class AppItem {
    private int rank;
    private String name;
    private String category;
    private double rating;
    private String size;
    private int iconRes;

    public AppItem(int rank, String name, String category, double rating, String size, int iconRes) {
        this.rank = rank;
        this.name = name;
        this.category = category;
        this.rating = rating;
        this.size = size;
        this.iconRes = iconRes;
    }

    public int getRank() { return rank; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getRating() { return rating; }
    public String getSize() { return size; }
    public int getIconRes() { return iconRes; }
}