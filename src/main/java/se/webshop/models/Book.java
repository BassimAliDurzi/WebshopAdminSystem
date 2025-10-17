package se.webshop.models;

public class Book extends Product{
    private String author;

    public Book(String articleNumber, String title, String description, double price, String author) {
        super(articleNumber, title, price, description);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    @Override
    public String category() {
        return "Book";
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
