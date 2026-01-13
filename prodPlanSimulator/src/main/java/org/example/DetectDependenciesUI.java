package org.example;

import org.example.pertcpm.GraphController;

import java.util.Scanner;

/**
 * The {@code DetectDependenciesUI} class represents a user interface for detecting circular dependencies
 * in a PERT/CPM graph.
 * <p>
 * This class uses the {@code detectCircularDependencies} method from the algorithm class to find cycles in the graph.
 * </p>
 */
public class DetectDependenciesUI implements Runnable {

    private final GraphController controller;
    private final Scanner scanner;

    /**
     * Constructs a new instance of {@code DetectDependenciesUI} with the provided controller.
     *
     * @param controller The controller responsible for managing the PERT/CPM graph and activity data.
     */
    public DetectDependenciesUI(GraphController controller) {
        this.controller = controller;
        this.scanner = new Scanner(System.in);
    }

    /**
     * Executes the circular dependency detection functionality.
     */
    @Override
    public void run() {
        boolean continueMenu = true;

        while (continueMenu) {
            System.out.println("\n--- USEI18 - DETECT CIRCULAR DEPENDENCIES --------------------------");

            System.out.println("\nOptions:");
            System.out.println("1 - Detect Dependencies");
            System.out.println("2 - Go Back to Main Menu");
            System.out.println("0 - Exit the Program");

            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.println("\n--------------------------------------------------------------");
                    System.out.println("                     Detect Dependencies                         ");
                    System.out.println("--------------------------------------------------------------");
                    boolean result = controller.detectCircularDependencies();
                    if (result) {
                        System.out.println("Circular dependency detected!");
                    } else {
                        System.out.println("\nNo circular dependencies were detected.");
                    }
                    break;
                case 2:
                    continueMenu = false; // Return to Main Menu
                    break;
                case 0:
                    System.out.println("Exiting program...");
                    System.exit(0); // Exit the program
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
}