package org.example.pertcpm;

import org.example.EarliestAndLatestTimes;
import org.example.ReadFilesGraph;
import org.example.TopologicalSort;
import org.example.graph.Graph;
import org.example.pertcpm.map.MapGraph;

import java.io.FileWriter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import java.io.IOException;

public class GraphController {

    private static GraphController instance;
    public Graph<Activity, Void> graph;

    /**
     * Private constructor to initialize the graph.
     */
    private GraphController() {
        this.graph = new MapGraph<>(true);
    }

    /**
     * Returns the singleton instance of the GraphController.
     *
     * @return the singleton instance of GraphController
     */
    public static GraphController getInstance() {
        if (instance == null) {
            instance = new GraphController();
        }
        return instance;
    }

    /**
     * Loads the graph from a CSV file.
     *
     * @param activitiesFilePath the path to the CSV file containing activity data
     * @throws IOException if an I/O error occurs while reading the file
     */
    public void loadCSVFiles(String activitiesFilePath) throws IOException {
        this.graph = ReadFilesGraph.loadGraphFromCSV(activitiesFilePath);
    }

    /**
     * Returns the graph.
     *
     * @return the graph
     */
    public Graph<Activity, Void> getGraph() {
        return graph;
    }

    /**
     * Detects if there are any circular dependencies in the graph.
     *
     * @return true if a circular dependency is detected, false otherwise
     */
    public boolean detectCircularDependencies() {
        return DetectDependencies.detectCircularDependencies(graph);
    }

    public List<Activity> topologicalSort() throws IllegalStateException {
        return TopologicalSort.sort(graph);
    }

    /**
     * Calculates the earliest and latest times for each activity in the graph.
     *
     * @return a map of activities to their earliest and latest times
     */
    public Map<Activity, EarliestAndLatestTimes.Times> calculateActivityTimes() {
        return EarliestAndLatestTimes.calculateTimes(graph);
    }
    public void setGraph(Graph<Activity, Void> graph) {
        this.graph = graph;
    }


    public void exportScheduleToCSV(String filePath) throws IOException {
        // Assuming calculateActivityTimes() is implemented and returns the times map
        Map<Activity, EarliestAndLatestTimes.Times> activityTimes = calculateActivityTimes();

        try (FileWriter writer = new FileWriter(filePath)) {
            // Write the header
            writer.write("act_id,cost,duration,es,ls,ef,lf,slack,dependencies\n");

            for (Map.Entry<Activity, EarliestAndLatestTimes.Times> entry : activityTimes.entrySet()) {
                Activity activity = entry.getKey();
                EarliestAndLatestTimes.Times times = entry.getValue();

                // Use methods from Times to get earliest/latest start/finish
                int es = times.getEs();
                int ef = times.getEf();
                int ls = times.getLs();
                int lf = times.getLf();
                int duration1 = activity.getDuration();
                // Calculate slack
                int slack = ls - es;

                // Fetch dependencies (assuming BuildGraphUI.getDependencies exists)
                String dependencies = BuildGraphUI.getDependencies(graph, activity);
                // Write activity details to the CSV
                writer.write(activity.getId() + "," +
                        activity.getTotalCost() + "," +
                        activity.getDuration() + "," + // Escreve diretamente o valor de duração
                        es + "," +
                        ls + "," +
                        ef + "," +
                        lf + "," +
                        slack + "," +
                        dependencies + "\n");
            }
        }
    }



    // Método para identificar o caminho crítico

    public Map<Activity, Integer> calculateSlackTimes() {
        Map<Activity, EarliestAndLatestTimes.Times> activityTimes = calculateActivityTimes();
        Map<Activity, Integer> slackTimes = new HashMap<>();
        for (Activity activity : graph.vertices()) {
            EarliestAndLatestTimes.Times times = activityTimes.get(activity);
            int slack = times.latestStart - times.earliestStart;
            slackTimes.put(activity, slack);
        }
        return slackTimes;
    }



}



