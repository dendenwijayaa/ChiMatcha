package com.example.chimatcha;

public class MatchaItem {
    private String name;
    private String description;
    private String price;
    private String category;
    private int imageResId;
    private float rating;

    public MatchaItem(String name, String description, String price, String category, int imageResId, float rating) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.imageResId = imageResId;
        this.rating = rating;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getPrice() { return price; }
    public String getCategory() { return category; }
    public int getImageResId() { return imageResId; }
    public float getRating() { return rating; }
}
