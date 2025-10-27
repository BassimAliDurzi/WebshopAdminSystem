package se.webshop.models;

public class Clothes extends Product {
    private String size;

    //Clothes Constructor
    public Clothes(String articleNumber, String title, double price, String description, String size) {
        super(articleNumber, title, price, description);
        setSize(size);
    }

    // Get and Set "size"
    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        if (size == null || size.trim().isEmpty()) {
            throw new IllegalArgumentException("Size cannot be blank");
        }
        this.size = size.trim();
    }

    // Category override
    @Override
    public String category() {
        return "CLOTHES";
    }

    // ToString override
    @Override
    public String toString() {
        return  String.format("Product Type: %-10s | %s | Size: %-25s",
                category(), super.toString(), size);
    }
}
