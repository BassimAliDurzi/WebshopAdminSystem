package se.webshop.models;

import java.util.Objects;

public abstract class Product {

    private String articleNumber;
    private String title;
    private double price;
    private String description;


    // Product Constructor
    public Product(String articleNumber, String title, double price, String description) {
        setArticleNumber(articleNumber);
        setTitle(title);
        setPrice(price);
        setDescription(description);
    }

    // Get & Set "articleNumber"
    public String getArticleNumber() { return articleNumber; }

    public void setArticleNumber(String articleNumber) {
        if (articleNumber == null || articleNumber.trim().isEmpty())
            throw new IllegalArgumentException("articleNumber cannot be empty");
        this.articleNumber = articleNumber.trim();
    }

    // Get & Set "title"
    public String getTitle() { return title; }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty())
            throw new IllegalArgumentException("title cannot be empty");
        this.title = title.trim();
    }

    // Get & Set "price"
    public double getPrice() { return price; }

    public void setPrice(double price) {
        if (price < 0) throw new IllegalArgumentException("price cannot be negative");
        this.price = price;
    }

    // Get & Set "description"
    public String getDescription() { return description; }

    public void setDescription(String description) {
        this.description = (description == null) ? "" : description.trim();
    }

    // Abstract Method: category
    public abstract String category();


    // ToString override
    @Override
    public String toString() {
        return  String.format("Article Number: %-15s | Title: %-25s | Price: %-10.2f | Description: %-50s",
                articleNumber, title, price, description);
    }

}
