package org.example;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * The MaterialQuantityTrackerUI class provides a user interface to display material quantities.
 * It loads data from CSV files, builds a production tree, and then builds a MaterialQuantityTracker
 * using the production tree. Finally, it displays the materials in both ascending and descending order of quantity.
 */
public class MaterialQuantityTrackerUI {

    /**
     * Displays the material quantities tracked in the production tree.
     * This method loads data from CSV files, builds a production tree, and then builds a MaterialQuantityTracker using the production tree.
     * It then displays the materials in both ascending and descending order of quantity.
     */
    public static void showMaterialQuantities() {
        String itemsFile = "items.csv";
        String operationsFile = "operations.csv";
        String booFile = "boo_v2.csv";

        // Data structures
        Map<Integer, Item> items = new HashMap<>();
        Map<Integer, Operation> operations = new HashMap<>();
        Map<Operation, List<Object>> operationItems = new HashMap<>();
        Map<Operation, Map<Operation, Double>> subOpsMap = new HashMap<>();
        Map<Operation, Map<Item, Double>> subItemsMap = new HashMap<>();

        // Load data from CSV files
        try {
            ReadFiles.loadItemsFromFile(itemsFile, items);
            ReadFiles.loadOperationsFromFile(operationsFile, operations);
            ReadFiles.readBooData(booFile, operations, items, operationItems, subOpsMap, subItemsMap);
        } catch (Exception e) {
            e.printStackTrace();
            return;  // Exit if loading files fails
        }

        // Build the production tree
        ProductionTree productionTree = new ProductionTree();
        productionTree.buildTree(operationItems, subOpsMap, subItemsMap);

        // Build the MaterialQuantityTracker using the production tree
        MaterialQuantityTracker tracker = MaterialQuantityTracker.buildFromProductionTree(productionTree);

        // Display materials in ascending order
        System.out.println("\n=== Material Quantity Tracking ===");
        System.out.println("Materials in ascending order of quantity:");
        List<MaterialQuantityEntry> ascendingOrder = tracker.getMaterialsInOrder(true);
        for (MaterialQuantityEntry entry : ascendingOrder) {
            System.out.println(entry);
        }

        // Display materials in descending order
        System.out.println("\nMaterials in descending order of quantity:");
        List<MaterialQuantityEntry> descendingOrder = tracker.getMaterialsInOrder(false);
        for (MaterialQuantityEntry entry : descendingOrder) {
            System.out.println(entry);
        }
    }
}
