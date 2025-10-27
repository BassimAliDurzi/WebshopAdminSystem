package se.webshop.ui;

import java.util.Scanner;

public class ConsoleUI implements UI {

    private Scanner in;

    public ConsoleUI() {
        this.in = new Scanner(System.in);
    }

    @Override
    public String prompt(String message) {
        System.out.println(message + " ");
        String answer = in.nextLine();
        return answer == null ? "" : answer.trim();
    }

    @Override
    public void info(String message) {
        System.out.println(message);
    }

    @Override
    public String menu() {
        System.out.println("\n##### Webshop Admin System #####");
        System.out.println("      ### Menu Options ###");
        System.out.println("1. Add New Product");
        System.out.println("2. Products List");
        System.out.println("3. Find Product By Article Number");
        System.out.println("4. Save Products To File");
        System.out.println("5. Load Products From File");
        System.out.println("6. Exit");
        System.out.println("###################################");
        System.out.print("Enter your choice: ");

        String choice = in.nextLine();
        return choice == null ? "" : choice.trim();
    }
}
