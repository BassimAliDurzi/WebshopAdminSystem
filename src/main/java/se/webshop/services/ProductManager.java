package se.webshop.services;

import se.webshop.models.Book;
import se.webshop.models.Clothes;
import se.webshop.models.Electronic;
import se.webshop.models.Product;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class ProductManager {

    // Default file's path which is used to save and load data from the file products.txt
    private static final String DEFAULT_FILE = "C:/Users/bassi/OneDrive/Desktop/products.txt";

    // Create a list to save all products
    private final List<Product> products = new ArrayList<>();

    // Get products from the current list
    public List<Product> getProducts() {
        return products;
    }

    public ProductManager() {
        loadFromFile(); // Load data from default file when run app.
    }


    // Method to add new product
    public boolean addProduct(Product product) {
        if (product == null || findByArticleNumber(product.getArticleNumber()).isPresent()) {
            return false;
        }
        return products.add(product);
    }

    // Method to find product by article number.
    public Optional<Product> findByArticleNumber(String articleNumber) {
        if (articleNumber == null) {
            return Optional.empty();
        }

        String key = articleNumber.trim();
        return products.stream()
                .filter(product -> product.getArticleNumber().equalsIgnoreCase(key))
                .findFirst();
    }

    public void saveToFile() {
        saveToFile(DEFAULT_FILE);
    }

    public void loadFromFile() {
        loadFromFile(DEFAULT_FILE);
    }

    // Method to save data to default file
    public void saveToFile(String path) {
        Objects.requireNonNull(path, "path"); /* Check if the path exists */
        try {
            Path p = Paths.get(path); /* Convert string path to Path object */
            // Ensure parent directories exist
            if (p.getParent() != null) {
                Files.createDirectories(p.getParent());
            }
            try (BufferedWriter w = Files.newBufferedWriter(p, StandardCharsets.UTF_8)) {
                for (Product prod : products) {
                    w.write(serialize(prod)); // Convert product into line
                    w.newLine();
                }
            }
        } catch (IOException ex) {
            throw new RuntimeException("Failed to save products to file: " + ex.getMessage(), ex);
        }
    }

    // Method to load data from the default file and save them in products list.
    public void loadFromFile(String path) {
        Objects.requireNonNull(path, "path");
        Path p = Paths.get(path);
        // If the file doesn't exist, make products list empty
        if (!Files.exists(p)) {
            products.clear();
            return;
        }
        try (BufferedReader r = Files.newBufferedReader(p, StandardCharsets.UTF_8)) {
            List<Product> loaded = new ArrayList<>();
            String line;
            while ((line = r.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                Product prod = deserialize(line); // Convert into Product object
                if (prod != null) {
                    loaded.add(prod); // Add product to "loaded" list
                }
            }

            products.clear();
            products.addAll(loaded);  // add all products in loaded list to products list
        } catch (IOException ex) {
            throw new RuntimeException("Failed to load products from file: " + ex.getMessage(), ex);
        }
    }

    // Method to convert Product object into a semicolon separated line
    private String serialize(Product p) {
        String category;
        String specialField;
        if (p instanceof Book b) {
            category = "BOOK";
            specialField = b.getAuthor();
        } else if (p instanceof Electronic e) {
            category = "ELECTRONIC";
            specialField = e.getBrand();
        } else if (p instanceof Clothes c) {
            category = "CLOTHES";
            specialField = c.getSize();
        } else {
            category = p.getClass().getSimpleName().toUpperCase();
            specialField = "";
        }

        return String.join(";",
                category,
                p.getArticleNumber(),
                p.getTitle(),
                Double.toString(p.getPrice()),
                p.getDescription(),
                specialField
        );
    }

    // Method to convert one text line back into a Product object
    private Product deserialize(String line) {
        String[] parts = line.split(";");
        if (parts.length < 6) return null;

        String type = parts[0];
        String article = parts[1];
        String title = parts[2];
        double price;
        try {
            price = Double.parseDouble(parts[3]);
        } catch (NumberFormatException e) {
            return null;
        }
        String description = parts[4];
        String specialField = parts[5];

        return switch (type) {
            case "BOOK" -> new Book(article, title, price, description, specialField);
            case "ELECTRONIC" -> new Electronic(article, title, price, description, specialField);
            case "CLOTHES" -> new Clothes(article, title, price, description, specialField);
            default -> null;
        };
    }
}
