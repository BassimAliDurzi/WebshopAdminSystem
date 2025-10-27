package se.webshop.models;

public class Book extends Product {
    private String author;

    // Book Constructor
    public Book(String articleNumber, String title, double price, String description, String author) {
        super(articleNumber, title, price, description);
        setAuthor(author);
    }

    // Get And Set "author"
    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be blank");
        }
        this.author = author.trim();
    }

    // Category override
    @Override
    public String category() {
        return "BOOK";
    }

    // ToString override
    @Override
    public String toString() {
        return  String.format("Product Type: %-10s | %s | Author: %-25s",
                category(), super.toString(), author);
    }
}
