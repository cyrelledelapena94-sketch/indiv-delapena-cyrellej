package com.joysistvi.s12.activity;

import java.util.Scanner;

public class LoadRegistrationCLI {

    // Isang scanner lang para lahat ng methods
    static Scanner scanner = new Scanner(System.in);

    // Pang-control kung tatakbo pa ang menus
    static boolean running = true;

    public static void main(String[] args) {

        // Start ng program
        dialUssdCode();
    }

    // Tinitingnan kung tama ang USSD code
    public static void dialUssdCode() {

        System.out.println("Dial *143# to access Globe Services");
        System.out.print("Enter USSD Code: ");

        String code = scanner.nextLine();

        if (code.equals("*143#")) {
            promptMainMenu();
        } else {
            System.out.println("Invalid USSD Code.");
        }
    }

    // Main menu
    public static void promptMainMenu() {

        while (running) {

            clearScreen();

            System.out.println("        * Load Registration *");
            System.out.println("    [1] Go+");
            System.out.println("    [2] Go");
            System.out.println("    [3] GoEXTRA");
            System.out.println("    [4] UNLI 5G");
            System.out.println("    [5] ALLNET");
            System.out.println("    [0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {
                case 1:
                    goPlusPromo();
                    break;
                case 2:
                    goPromo();
                    break;
                case 3:
                    goExtraPromo();
                    break;
                case 4:
                    unli5GPromo();
                    break;
                case 5:
                    allNetPromo();
                    break;
                case 0:
                    running = false;
                    System.out.println("Program ended.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // Go+ Menu
    public static void goPlusPromo() {

        while (running) {

            clearScreen();

            System.out.println("*** Go+ Promos ***");
            System.out.println("[1] Go+99");
            System.out.println("[2] Go+129");
            System.out.println("[3] Go+149");
            System.out.println("[4] Back");
            System.out.println("[0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {
                case 1:
                    promoDetailsMenu("Go+99", "Get 8 GB for all sites + 8GB");
                    return;
                case 2:
                    promoDetailsMenu("Go+129", "More data for surfing");
                    return;
                case 3:
                    promoDetailsMenu("Go+149", "More data and rewards");
                    return;
                case 4:
                    return;
                case 0:
                    running = false;
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // Go Menu
    public static void goPromo() {

        while (running) {

            clearScreen();

            System.out.println("*** Go Promos ***");
            System.out.println("[1] Go50");
            System.out.println("[2] Go90");
            System.out.println("[3] Go120");
            System.out.println("[4] Back");
            System.out.println("[0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {
                case 1:
                    promoDetailsMenu("Go50", "Basic internet promo");
                    return;
                case 2:
                    promoDetailsMenu("Go90", "More data for browsing");
                    return;
                case 3:
                    promoDetailsMenu("Go120", "Best value promo");
                    return;
                case 4:
                    return;
                case 0:
                    running = false;
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // GoEXTRA Menu
    public static void goExtraPromo() {

        while (running) {

            clearScreen();

            System.out.println("*** GoEXTRA Promos ***");
            System.out.println("[1] GoEXTRA99");
            System.out.println("[2] GoEXTRA129");
            System.out.println("[3] GoEXTRA149");
            System.out.println("[4] Back");
            System.out.println("[0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {
                case 1:
                    promoDetailsMenu("GoEXTRA99", "With extra data");
                    return;
                case 2:
                    promoDetailsMenu("GoEXTRA129", "With extra rewards");
                    return;
                case 3:
                    promoDetailsMenu("GoEXTRA149", "More data and rewards");
                    return;
                case 4:
                    return;
                case 0:
                    running = false;
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // UNLI 5G Menu
    public static void unli5GPromo() {

        while (running) {

            clearScreen();

            System.out.println("*** UNLI 5G Promos ***");
            System.out.println("[1] UNLI 5G 99");
            System.out.println("[2] UNLI 5G 149");
            System.out.println("[3] UNLI 5G 199");
            System.out.println("[4] Back");
            System.out.println("[0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {
                case 1:
                    promoDetailsMenu("UNLI 5G 99", "Unlimited 5G access");
                    return;
                case 2:
                    promoDetailsMenu("UNLI 5G 149", "More days of unlimited 5G");
                    return;
                case 3:
                    promoDetailsMenu("UNLI 5G 199", "Extended unlimited 5G");
                    return;
                case 4:
                    return;
                case 0:
                    running = false;
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // ALLNET Menu
    public static void allNetPromo() {

        while (running) {

            clearScreen();

            System.out.println("*** ALLNET Promos ***");
            System.out.println("[1] ALLNET99");
            System.out.println("[2] ALLNET149");
            System.out.println("[3] ALLNET199");
            System.out.println("[4] Back");
            System.out.println("[0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {
                case 1:
                    promoDetailsMenu("ALLNET99", "All network calls and texts");
                    return;
                case 2:
                    promoDetailsMenu("ALLNET149", "More calls and texts");
                    return;
                case 3:
                    promoDetailsMenu("ALLNET199", "Best all network package");
                    return;
                case 4:
                    return;
                case 0:
                    running = false;
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // Details ng napiling promo
    public static void promoDetailsMenu(String promoName, String description) {

        while (running) {

            clearScreen();

            System.out.println("*** " + promoName + " Promo ***");
            System.out.println("-> " + description);
            System.out.println("[1] Subscribe");
            System.out.println("[2] Exit");

            int choice = getInput("Enter a choice: ");

            if (choice == 1) {
                System.out.println("You are now subscribed to " + promoName);
                running = false;
            } else if (choice == 2) {
                running = false;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    // Para hindi mag-crash pag text ang input
    public static int getInput(String prompt) {

        while (true) {

            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    // Clear screen
    public static void clearScreen() {

        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}