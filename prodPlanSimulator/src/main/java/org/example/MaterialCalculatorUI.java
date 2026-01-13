package org.example;

import java.util.Map;
import java.util.Scanner;

/**
 * This class represents the UI for the Material Calculator.
 * It provides a menu for users to interact with the Material Calculator.
 */
public class MaterialCalculatorUI implements Runnable {

    private final MaterialCalculator calculator;
    private final Scanner scanner;

    /**
     * Constructor for MaterialCalculatorUI.
     *
     * @param calculator The MaterialCalculator instance used to calculate material quantities.
     */
    public MaterialCalculatorUI(MaterialCalculator calculator) {
        this.calculator = calculator;
        this.scanner = new Scanner(System.in);
    }

    /**
     * Runs the UI, displaying the menu and handling user input.
     */
    @Override
    public void run() {
        boolean continueMenu = true;

        while (continueMenu) {
            System.out.println("===== USEI13 - MATERIAL CALCULATOR MENU =====");

            System.out.println("Options:");
            System.out.println("1 - Display Material Report");
            System.out.println("0 - Exit");

            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    displayMaterialReport();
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
     * Displays the material report, showing the total quantities of all materials.
     */
    private void displayMaterialReport() {
        Map<String, Double> materialTotals = calculator.calculateTotalMaterials();
        double totalSum = calculator.calculateTotalSum();
        System.out.println("=== Material Report ===");
        for (Map.Entry<String, Double> entry : materialTotals.entrySet()) {
            System.out.printf("Material: %s, Total Quantity: %.4f\n", entry.getKey(), entry.getValue());
        }
        System.out.printf("Total Sum of All Materials: %.4f\n", totalSum);
    }
}