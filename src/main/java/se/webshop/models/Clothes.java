package se.webshop.models;

public class Clothes extends Product{
    private String Size;

    public Clothes(String articleNumber, String title, double price, String description, String size) {
        super(articleNumber, title, price, description);
        Size = size;
    }

    public String getSize() {
        return Size;
    }

    public void setSize(String size) {
        Size = size;
    }


    @Override
    public String category() {
        return "Clothes";
    }

    public String toString() {
        return super.toString() + ", Size=" + Size;
    }
}
