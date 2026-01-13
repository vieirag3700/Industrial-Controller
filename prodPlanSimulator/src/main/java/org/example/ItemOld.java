package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ItemOld {
    private final String idItem;
    private final Priority priority;
    private final List<String> operations;
    private int currentOperationIndex;

    // Enum for Item priority
    public enum Priority {
        LOW, NORMAL, HIGH
    }

    // Constructor
    public ItemOld(String idItem, Priority priority, List<String> operations) {
        this.idItem = idItem;
        this.priority = priority;
        this.operations = operations;
        this.currentOperationIndex = 0;
    }

    // Factory method to create Item from a CSV line
    /**
     * fromCSV Complexity: O(n)
     */
    public static ItemOld fromCSV(String csvLine) {
        String[] fields = csvLine.split(";");
        if (fields.length < 3) {
            throw new IllegalArgumentException("Invalid CSV line format");
        }

        String idItem = fields[0].trim();
        Priority priority;
        try {
            priority = Priority.valueOf(fields[1].trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid priority value: " + fields[1]);
        }

        List<String> operations = new ArrayList<>(Arrays.asList(Arrays.copyOfRange(fields, 2, fields.length)));
        operations.removeIf(String::isEmpty);

        return new ItemOld(idItem, priority, operations);
    }

    // Get the next operation in the list
    /**
     * getNextOperation Complexity: O(1)
     */
    public String getNextOperation() {
        if (currentOperationIndex < operations.size()) {
            return operations.get(currentOperationIndex);
        }
        return null;
    }

    // Move to the next operation if available
    /**
     * moveToNextOperation Complexity: O(1)
     */
    public boolean moveToNextOperation() {
        if (currentOperationIndex < operations.size() - 1) {
            currentOperationIndex++;
            return true;
        }
        return false;
    }
    public List<String> getOperations() {
        return operations;
    }

    // Reset the operation index to the start
    public void resetOperations() {
        currentOperationIndex = 0;
    }

    // Check if there are remaining operations
    /**
     * hasMoreOperations Complexity: O(1)
     */
    public boolean hasMoreOperations() {
        return currentOperationIndex < operations.size();
    }

    // Check if the item has finished all operations
    public boolean isFinished() {
        return currentOperationIndex >= operations.size();
    }

    // Getters
    public String getIdItem() {
        return idItem;
    }

    public Priority getPriority() {
        return priority;
    }

    @Override
    public String toString() {
        return "Item{" +
                "idItem='" + idItem + '\'' +
                ", priority=" + priority +
                ", operations=" + operations +
                ", currentOperationIndex=" + currentOperationIndex +
                '}';
    }
}