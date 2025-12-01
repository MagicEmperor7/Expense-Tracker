package com.example.epensetracker;

public class Expense {
    private int id;
    private String title;
    private double amount;
    private String category;
    private String date;
    
    private String type;
    
    public Expense(int id, String title, double amount, String category, String date, String type) {
        this.id = id;
        this.title = title;
        this.amount = amount;
        this.category = category;
        this.date = date;
        this.type = type;
    }

    public Expense(String title, double amount, String category, String date, String type) {
        this.title = title;
        this.amount = amount;
        this.category = category;
        this.date = date;
        this.type = type;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public double getAmount() { return amount; }
    public String getCategory() { return category; }
    public String getDate() { return date; }
    public String getType() { return type; }
}
