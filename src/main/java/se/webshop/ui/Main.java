package se.webshop.ui;

import se.webshop.models.Book;
import se.webshop.models.Clothes;
import se.webshop.models.Electronic;
import se.webshop.models.Product;
import se.webshop.services.ProductManager;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        UI ui = new ConsoleUI();
        ProductManager pm = new ProductManager();

        boolean running = true;
        while (running) {
            String choice = ui.menu();
            switch (choice) {
                case "1" -> addProduct(ui, pm);
                case "2" -> listProducts(ui, pm.getProducts());
                case "3" -> findProduct(ui, pm);
                case "4" -> {
                    try {
                        pm.saveToFile();
                        ui.info("Products saved.");
                    } catch (RuntimeException ex) {
                        ui.info("Save failed: " + ex.getMessage());
                    }
                }
                case "5" -> {
                    try {
                        pm.loadFromFile();
                        ui.info("Products loaded.");
                    } catch (RuntimeException ex) {
                        ui.info("Load failed: " + ex.getMessage());
                    }
                }
                case "6" -> running = false;
                default -> ui.info("Invalid choice.");
            }
        }
    }

    private static void addProduct(UI ui, ProductManager pm) {

        String type;
        while (true) {
            type = ui.prompt("1 --> Book \n2 --> Electronic \n3 --> Clothes \nType:");
            if (type.equals("1") || type.equals("2") || type.equals("3")) {
                break;
            } else {
                ui.info("Invalid Choice. Please enter 1, 2, or 3.");
            }
        }

        String article = ui.prompt("Article Number");
        String title = ui.prompt("Title");
        String priceStr = ui.prompt("Price");
        String description = ui.prompt("Description");

        double price;
        try {
            price = Double.parseDouble(priceStr.trim());
        } catch (NumberFormatException e) {
            ui.info("Invalid price.");
            return;
        }

        Product product = null;

        switch (type) {
            case "1":
                product = new Book(article, title, price, description, ui.prompt("Author"));
                break;
            case "2":
                product = new Electronic(article, title, price, description, ui.prompt("Brand"));
                break;
            case "3":
                product = new Clothes(article, title, price, description, ui.prompt("Size"));
                break;
            default:
                ui.info("Unknown type.");
                break;
        }

        if (product == null) return;

        boolean ok = pm.addProduct(product);
        if (ok) ui.info("Product added.");
        else ui.info("Add failed (duplicate article number or invalid data).");
    }

    private static void listProducts(UI ui, List<Product> products) {
        if (products.isEmpty()) {
            ui.info("No products.");
            return;
        }

        ui.info("---- Products (sorted by Category) ----");
        products.stream()
                .sorted(Comparator.comparing(Product::category))
                .forEach(p -> ui.info(p.toString()));
    }

    private static void findProduct(UI ui, ProductManager pm) {
        String article = ui.prompt("Enter article number");
        Optional<Product> result = pm.findByArticleNumber(article);
        if (result.isPresent()) {
            ui.info(result.get().toString());
        } else {
            ui.info("No product found");
        }
    }

}