package se.webshop.ui;

public interface UI {

    // Ask user for input
    String prompt(String message);

    // Display info message to user
    void info(String message);

    // Display the main menu
    String menu();
}
