package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Utility class for reading data from CSV files.
 */

public class CSVReader {

    /**
     * Reads items from a CSV file and converts each line to an {@link ItemOld} object.
     * Ignores the header line and parses subsequent lines.
     *
     * @param filePath the path of the CSV file to read from
     * @return a list of {@link ItemOld} objects read from the CSV file
     */
    /**
     * readItemsFromCSV Complexity: O(n)
     */
    public static List<ItemOld> readItemsFromCSV(String filePath) {
        List<ItemOld> items = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            br.readLine(); // Skip header
            br.lines().forEach(line -> {
                try {
                    items.add(ItemOld.fromCSV(line));
                } catch (IllegalArgumentException e) {
                    System.err.println("Error parsing line: " + line + ". " + e.getMessage());
                }
            });
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
        return items;
    }

    /**
     * Reads machines from a CSV file and converts each line to a {@link Machine} object.
     * Ignores the header line and parses subsequent lines.
     *
     * @param filePath the path of the CSV file to read from
     * @return a list of {@link Machine} objects read from the CSV file
     */
    /**
     * readMachinesFromCSV Complexity: O(n)
     */
    public static List<Machine> readMachinesFromCSV(String filePath) {
        List<Machine> machines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            br.readLine(); // Skip header
            br.lines().forEach(line -> {
                try {
                    machines.add(Machine.fromCSV(line));
                } catch (IllegalArgumentException e) {
                    System.err.println("Error parsing line: " + line + ". " + e.getMessage());
                }
            });
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
        return machines;
    }
}
