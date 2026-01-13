package org.example;

import java.util.Scanner;

/**
 * This class represents the UI for updating material quantities in the production tree.
 */
public class ProductionTreeUpdaterUI implements Runnable {

    private final ProductionTreeUpdater updater;
    private final Scanner scanner;

    /**
     * Constructor for ProductionTreeUpdaterUI.
     *
     * @param updater The ProductionTreeUpdater instance used to update material quantities.
     */
    public ProductionTreeUpdaterUI(ProductionTreeUpdater updater) {
        this.updater = updater;
        this.scanner = new Scanner(System.in);
    }

    /**
     * Runs the UI, displaying the menu and handling user input.
     */
    @Override
    public void run() {
        boolean continueMenu = true;

        while (continueMenu) {
            System.out.println("===== USEI12 - UPDATE MATERIAL QUANTITIES MENU =====");

            System.out.println("Options:");
            System.out.println("1 - Update Material Quantities");
            System.out.println("2 - Go Back to Main Menu");
            System.out.println("0 - Exit the Program");

            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    updateMaterialQuantities();
                    break;
                case 2:
                    continueMenu = false;
                    break;
                case 0:
                    System.out.println("Exiting program...");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    /**
     * Prompts the user to enter the material ID and new quantity, then updates the material quantity.
     */
    private void updateMaterialQuantities() {
        System.out.println("\n--- Update Material Quantities ---");

        System.out.print("Enter the ID of the material to update: ");
        int materialId = scanner.nextInt();

        System.out.print("Enter the new quantity: ");
        double newQuantity = scanner.nextDouble();
        while (newQuantity <= 0) {
            System.out.println("Invalid quantity. Please try again.");
            System.out.print("Enter the new quantity: ");
            newQuantity = scanner.nextDouble();
        }
        scanner.nextLine();

        boolean success = updater.updateQuantity(materialId, newQuantity);

        if (success) {
            System.out.println("\n\nMaterial quantity updated successfully.");
        } else {
            System.out.println("\n\nError: Could not update the material quantity. Please try again.");
        }
    }
}