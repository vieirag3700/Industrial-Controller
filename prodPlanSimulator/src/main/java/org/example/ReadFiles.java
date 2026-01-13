package org.example;

import org.example.pertcpm.Activity;
import org.example.pertcpm.map.MapGraph;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class ReadFiles {

    public static void loadItemsFromFile(String path, Map<Integer, Item> items) throws IOException {
        try (Scanner fileScanner = new Scanner(new File(path))) {
            if (fileScanner.hasNextLine()) {
                fileScanner.nextLine(); // Skip header
            }
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] columns = line.split(";");

                if (columns.length >= 2) {
                    int itemId = Integer.parseInt(columns[0]);
                    String itemName = columns[1];
                    items.put(itemId, new Item(itemId, itemName));
                }
            }
        }
    }

    public static void loadOperationsFromFile(String path, Map<Integer, Operation> operations) throws IOException {
        try (Scanner fileScanner = new Scanner(new File(path))) {
            if (fileScanner.hasNextLine()) {
                fileScanner.nextLine(); // Skip header
            }
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] columns = line.split(";");
                if (columns.length >= 2) {
                    int operationId = Integer.parseInt(columns[0]);
                    String operationName = columns[1].trim(); // Remove espaços extras
                    operations.put(operationId, new Operation(operationId, operationName));
                }
            }
        }
    }


    public static void readBooData(String path, Map<Integer, Operation> operations, Map<Integer, Item> items,
                                   Map<Operation, List<Object>> operationItems, Map<Operation, Map<Operation, Double>> subOpsMap,
                                   Map<Operation, Map<Item, Double>> subItemsMap) throws Exception {
        Scanner fileScanner = new Scanner(new File(path));

        try {
            fileScanner.nextLine(); // Skip header
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] columns = line.split(";");

                Operation operation = operations.get(Integer.parseInt(columns[0]));
                Item item = items.get(Integer.parseInt(columns[1]));
                double itemQuantity = Double.parseDouble(columns[2].replace(",", "."));

                List<Object> itemDetails = new ArrayList<>();
                itemDetails.add(item);
                itemDetails.add(itemQuantity);

                operationItems.put(operation, itemDetails);

                Map<Operation, Double> subOperations = extractSubOperations(columns, operations);
                subOpsMap.put(operation, subOperations);

                Map<Item, Double> subItems = extractSubItems(columns, items);
                subItemsMap.put(operation, subItems);
            }
        } finally {
            fileScanner.close();
        }
    }

    private static Map<Operation, Double> extractSubOperations(String[] columns, Map<Integer, Operation> operations) {
        Map<Operation, Double> subOps = new LinkedHashMap<>();
        int index = 4;

        while (index < columns.length && !columns[index].equals(")")) {
            if (columns[index] != null && !columns[index].isEmpty()) {
                Operation subOperation = operations.get(Integer.parseInt(columns[index]));
                double quantity = Double.parseDouble(columns[++index].replace(",", "."));
                subOps.put(subOperation, quantity);
            }
            index++;
        }

        return subOps;
    }

    private static Map<Item, Double> extractSubItems(String[] columns, Map<Integer, Item> items) {
        Map<Item, Double> subItems = new LinkedHashMap<>();

        int index = 4;
        while (index < columns.length && !columns[index].equals(")")) {
            index++;
        }
        index++;

        while (index < columns.length && !columns[index].equals(")")) {
            try {
                if (columns[index] != null && !columns[index].isEmpty() && columns[index].matches("\\d+")) {
                    Item subItem = items.get(Integer.parseInt(columns[index]));
                    double quantity = Double.parseDouble(columns[++index].replace(",", "."));
                    subItems.put(subItem, quantity);
                }
            } catch (NumberFormatException e) {
                System.err.println("Skipping invalid entry: " + columns[index]);
            }
            index++;
        }

        return subItems;
    }
}
