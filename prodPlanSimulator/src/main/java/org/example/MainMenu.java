// MainMenu.java
package org.example;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class MainMenu {

    private final Controller controller;
    private final MenuBDDAD menuBDDAD;


    public MainMenu() {
        this.controller = new Controller();
        this.menuBDDAD = new MenuBDDAD();

    }

    // Method to display the main menu
    public void displayMenu() {
        Scanner scanner = new Scanner(System.in);


        int choice = -1;
        while (choice != 0) {
            System.out.println("===== Main Menu =====");
            System.out.println("1. ESINF");
            System.out.println("2. BDDAD");
            System.out.println("3. Show Production Tree");
            System.out.println("4. Show Materials Tree");
            System.out.println("5. Export Simulation to csv");
            System.out.println("0. Exit");
            System.out.print("Select an option: ");

            choice = scanner.nextInt();
            scanner.nextLine();  // Consume the newline

            switch (choice) {
                case 1:
                    Menu.menu();
                    break;
                case 2:
                    menuBDDAD.displayMenu();
                    break;
                case 3:
                    new ShowProductionTreeUI(controller).run();
                    break;
                case 4:
                    new ShowMaterialsTreeUI(controller).run();
                    break;
                case 5:
                    List<ItemOld> itemsOld = CSVReader.readItemsFromCSV("articles.csv");
                    List<Machine> machines = CSVReader.readMachinesFromCSV("workstations.csv");
                    ProductionSimulator simulator = new ProductionSimulator(itemsOld, machines);
                    simulator.runSimulation();
                    System.out.println("Simulação e exportação concluídas.");
                    break;
                case 0:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
}