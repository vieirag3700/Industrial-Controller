package org.example;

import java.util.List;
import java.util.Scanner;

/**
 * The QualityCheckUI class provides a user interface for managing quality checks.
 * It allows users to view the next priority check, view all pending checks, complete a check,
 * and view the remaining check count. This class implements the Runnable interface to support running in a separate thread.
 */
class QualityCheckUI implements Runnable {
    private final QualityCheckManager manager;
    private final Scanner scanner;

    /**
     * Constructs a new QualityCheckUI with the specified QualityCheckManager.
     *
     * @param manager the QualityCheckManager to use for managing quality checks
     */
    public QualityCheckUI(QualityCheckManager manager) {
        this.manager = manager;
        this.scanner = new Scanner(System.in);
    }

    /**
     * Runs the quality check management user interface.
     * Displays a menu of options and processes user input to manage quality checks.
     */
    @Override
    public void run() {
        boolean running = true;

        while (running) {
            System.out.println("\n===== QUALITY CHECK MANAGEMENT =====");
            System.out.println("1. View Next Priority Check");
            System.out.println("2. View All Pending Checks");
            System.out.println("3. Complete a Check");
            System.out.println("4. View Remaining Check Count");
            System.out.println("0. Exit");

            System.out.print("\nEnter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Clear buffer

            switch (choice) {
                case 1:
                    viewNextCheck();
                    break;
                case 2:
                    viewAllPendingChecks();
                    break;
                case 3:
                    completeCheck();
                    break;
                case 4:
                    viewRemainingCount();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    /**
     * Displays the next priority quality check.
     * If there are no pending checks, it informs the user.
     */
    private void viewNextCheck() {
        QualityCheck next = manager.getNextCheck();
        if (next != null) {
            System.out.println("\nNext Priority Check:");
            System.out.println(next);
        } else {
            System.out.println("\nNo pending quality checks.");
        }
    }

    /**
     * Displays all pending quality checks in priority order.
     * If there are no pending checks, it informs the user.
     */
    private void viewAllPendingChecks() {
        List<QualityCheck> pendingChecks = manager.getPendingChecks();
        if (!pendingChecks.isEmpty()) {
            System.out.println("\nPending Quality Checks (In Priority Order):");
            for (int i = 0; i < pendingChecks.size(); i++) {
                System.out.printf("\n%d. %s", i + 1, pendingChecks.get(i));
            }
        } else {
            System.out.println("\nNo pending quality checks.");
        }
    }

    /**
     * Prompts the user to enter the ID of a quality check to complete.
     * Marks the specified quality check as completed if it is valid and not already completed.
     */
    private void completeCheck() {
        System.out.print("\nEnter the ID of the check to complete: ");
        int checkId = scanner.nextInt();

        if (manager.completeCheck(checkId)) {
            System.out.println("Quality check completed successfully.");
        } else {
            System.out.println("Failed to complete quality check. Check ID may be invalid or already completed.");
        }
    }

    /**
     * Displays the count of remaining quality checks.
     */
    private void viewRemainingCount() {
        int count = manager.getRemainingCheckCount();
        System.out.printf("\nRemaining quality checks: %d\n", count);
    }
}
