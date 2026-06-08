package com.example.chimatcha;

public class BranchItem {
    private String name;
    private String address;
    private String openingHours;
    private int imageResId;

    public BranchItem(String name, String address, String openingHours, int imageResId) {
        this.name = name;
        this.address = address;
        this.openingHours = openingHours;
        this.imageResId = imageResId;
    }

    public String getName() { return name; }
    public String getAddress() { return address; }
    public String getOpeningHours() { return openingHours; }
    public int getImageResId() { return imageResId; }
}
