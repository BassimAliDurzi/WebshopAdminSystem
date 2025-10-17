package se.webshop.models;

public class Electronic extends Product {
    private String brand;

    public Electronic(String articleNumber, String title, double price, String description, String brand) {
        super(articleNumber, title, price, description);
        this.brand = brand;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }


    @Override
    public String category() {
        return "Electronic";
    }

    @Override
    public String toString() {
        return super.toString() + ", brand=" + brand;
    }
}
