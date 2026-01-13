package org.example;

import org.example.pertcpm.Activity;
import org.example.pertcpm.map.MapGraph;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReadFilesGraph {
    public static MapGraph<Activity, Void> loadGraphFromCSV(String filePath) throws IOException {
    MapGraph<Activity, Void> graph = new MapGraph<>(true);
    Map<String, Activity> activities = new HashMap<>();
    List<String[]> dependenciesToProcess = new ArrayList<>();

    try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
        String line = br.readLine(); // Skip header
        if (line == null) throw new IOException("Empty file: " + filePath);

        while ((line = br.readLine()) != null) {
            String[] parts = splitCSVLine(line);

            if (parts.length < 6) {
                System.err.println("Skipping invalid line: " + line);
                continue;
            }

            String actId = parts[0].trim();
            String description = parts[1].trim();
            int duration;
            double totalCost;


            try {
                duration = Integer.parseInt(parts[2].trim());
                totalCost = Double.parseDouble(parts[4].trim());
            } catch (NumberFormatException e) {
                System.err.println("Invalid numeric value in activity " + actId + ": " + e.getMessage());
                continue;
            }

            Activity activity = new Activity(actId, description, duration, totalCost);
            if (activity.isValid()) {
                activities.put(actId, activity);
                graph.addVertex(activity); // Adicionar vértice
            } else {
                System.err.println("Skipping invalid activity: " + actId);
                continue;
            }

            // Armazenar dependências para processamento posterior
            dependenciesToProcess.add(new String[]{actId, parts[5]});
        }
    }

    for (String[] dependencyData : dependenciesToProcess) {
        String actId = dependencyData[0];
        String[] rawDependencies = dependencyData[1].replace("\"", "").split(",");

        Activity activity = activities.get(actId);
        if (activity == null) continue;

        for (String dependency : rawDependencies) {
            dependency = dependency.trim();
            Activity dependencyActivity = activities.get(dependency);
            if (dependencyActivity != null) {
                graph.addEdge(dependencyActivity, activity, null); // Aresta sem peso
            } else if (!dependency.isEmpty()) {
                System.err.println("Invalid dependency: " + dependency + " for activity " + actId);
            }
        }
    }

    return graph;
}


    private static String[] splitCSVLine(String line) {
        List<String> result = new ArrayList<>();
        StringBuilder currentField = new StringBuilder();
        boolean insideQuotes = false;

        for (char c : line.toCharArray()) {
            if (c == '"') {
                insideQuotes = !insideQuotes;
            } else if (c == ',' && !insideQuotes) {
                result.add(currentField.toString());
                currentField.setLength(0);
            } else {
                currentField.append(c);
            }
        }
        result.add(currentField.toString()); // Último campo
        return result.toArray(new String[0]);
    }
}
