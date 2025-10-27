package se.webshop.models;

public class Electronic extends Product {
    private String brand;

    //Electronic Constructor
    public Electronic(String articleNumber, String title, double price, String description, String brand) {
        super(articleNumber, title, price, description);
        setBrand(brand);
    }

    // Get and Set "brand"
    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        if (brand == null || brand.trim().isEmpty()) {
            throw new IllegalArgumentException("Brand cannot be blank");
        }
        this.brand = brand.trim();
    }

    // Category override
    @Override
    public String category() {
        return "ELECTRONIC";
    }

    // ToString override
    @Override
    public String toString() {
        return  String.format("Product Type: %-10s | %s | Brand: %-25s",
                category(), super.toString(), brand);
    }
}
