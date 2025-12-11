package com.example.educare;

public class CareerModel {
    private String title;
    private String company;
    private String detail;
    private String description;
    private int poster;
    private String category;

    public CareerModel(String title, String company, String detail, String description, int poster, String category) {
        this.title = title;
        this.company = company;
        this.detail = detail;
        this.description = description;
        this.poster = poster;
        this.category = category;
    }

    public String getTitle() { return title; }
    public String getCompany() { return company; }
    public String getDetail() { return detail; }
    public String getDescription() { return description; }
    public int getPoster() { return poster; }
    public String getCategory() { return category; }
}
