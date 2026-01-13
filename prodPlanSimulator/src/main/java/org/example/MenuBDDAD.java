package org.example;
import java.sql.Connection;
import java.util.Scanner;

public class MenuBDDAD {

    public void displayMenu() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\nMenu BDDAD:");
            System.out.println("1 - US12");
            System.out.println("2 - US13");
            System.out.println("3 - US14");
            System.out.println("4 - US15");
            System.out.println("5 - US16");
            System.out.println("6 - US17");
            System.out.println("7 - US18");
            System.out.println("0 - Exit");

            System.out.print("Select an option: ");
            int option = scanner.nextInt();
            scanner.nextLine();
            switch (option) {

                case 0 -> {
                    System.out.println("Exiting Menu BDDAD...");
                    return;
                }

                default -> System.out.println("Invalid option. Please try again.");
            }
        }
    }

}
