package TheAwakening;

import java.util.Scanner;

public class TheAwakening {

    private Scanner input;
    private boolean running;

    // Constructor
    public TheAwakening() {
        input = new Scanner(System.in);
        running = true;
    }

    // Main method
    public static void main(String[] args) {

        TheAwakening game = new TheAwakening();

        game.start();
    }

    // Starts the game
    public void start() {

        System.out.println("==================================================");
        System.out.println("                 SHADOW SYSTEM");
        System.out.println("                  THE AWAKENING");
        System.out.println("==================================================");

        System.out.println();
        System.out.println("             [ SYSTEM INITIALIZED ]");
        System.out.println();
        System.out.println("                  Welcome, Hunter.");
        System.out.println("               Your journey begins now.");

        while (running) {

            displayMenu();

            System.out.print("\nSelect an option: ");

            String choice = input.nextLine();

            switch (choice) {

                case "1":
                    startGame();
                    break;

                case "2":
                    hunterProfile();
                    break;

                case "3":
                    dailyQuests();
                    break;

                case "4":
                    instructions();
                    break;

                case "5":
                    exitGame();
                    break;

                default:
                    System.out.println("\n[SYSTEM] Invalid selection. Try again.");
            }
        }

        input.close();
    }

    // Displays the main menu
    private void displayMenu() {

        System.out.println("\n==================================================");
        System.out.println("                    MAIN MENU");
        System.out.println("==================================================");

        System.out.println("          [1] Start Game");
        System.out.println("          [2] Hunter Profile");
        System.out.println("          [3] Daily Quests");
        System.out.println("          [4] Instructions");
        System.out.println("          [5] Exit System");

        System.out.println("==================================================");
    }

    // Starts a new adventure
    private void startGame() {

        System.out.println("\n[SYSTEM] Preparing your awakening...");
        System.out.println("[SYSTEM] Your adventure will begin soon!");
    }

    // Displays hunter information
    private void hunterProfile() {

        System.out.println("\n========== HUNTER PROFILE ==========");
        System.out.println("Name: Unknown Hunter");
        System.out.println("Level: 1");
        System.out.println("Rank: E-Rank");
        System.out.println("Class: Not Assigned");
        System.out.println("Health: 100");
        System.out.println("Experience: 0 XP");
        System.out.println("====================================");
    }

    // Displays daily quests
    private void dailyQuests() {

        System.out.println("\n========== DAILY QUESTS ==========");
        System.out.println("[1] Defeat 5 Monsters");
        System.out.println("[2] Explore a Dungeon");
        System.out.println("[3] Survive the Dungeon");
        System.out.println("==================================");
    }

    // Displays game instructions
    private void instructions() {

        System.out.println("\n========== SYSTEM GUIDE ==========");
        System.out.println("Welcome to Shadow System.");
        System.out.println("Complete quests to earn experience.");
        System.out.println("Defeat monsters to gain rewards.");
        System.out.println("Level up to become a stronger hunter.");
        System.out.println("Explore dungeons and discover your abilities.");
        System.out.println("==================================");
    }

    // Exits the game
    private void exitGame() {

        System.out.println("\n[SYSTEM] Disconnecting...");
        System.out.println("[SYSTEM] Thank you for playing, Hunter.");

        running = false;
    }
}