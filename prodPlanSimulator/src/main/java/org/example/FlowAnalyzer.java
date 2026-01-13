package org.example;

import java.util.*;

/**
 * The FlowAnalyzer class is responsible for analyzing the flow of items through various stations.
 * It generates a flow map, sorts the flow, and displays the paths and transitions of items.
 */
public class FlowAnalyzer {

    private Map<String, Map<String, Integer>> stationFlow = new HashMap<>();
    private Set<String> processedArticles = new HashSet<>();

    /**
     * Generates the station flow based on the list of items.
     *
     * @param items the list of items to analyze
     */
    /**
     * generateStationFlow Complexity: O(n * m)
     */
    public void generateStationFlow(List<ItemOld> items) {
        for (ItemOld item : items) {//O(n)
            if (processedArticles.contains(item.getIdItem())) {
                continue;
            }
            processedArticles.add(item.getIdItem());

            List<String> operations = item.getOperations();
            for (int i = 0; i < operations.size() - 1; i++) {
                String currentStation = operations.get(i);
                String nextStation = operations.get(i + 1);
                stationFlow.computeIfAbsent(currentStation, k -> new HashMap<>())//O(m)
                        .merge(nextStation, 1, Integer::sum);
            }
        }
    }

    /**
     * Returns the station flow map.
     *
     * @return the station flow map
     */
    public Map<String, Map<String, Integer>> getStationFlow() {
        return stationFlow;
    }

    /**
     * Sorts the station flow based on the number of transitions.
     *
     * @return a sorted map of station flows
     */
    /**
     * sortStationFlow Complexity: O(s * log(s))
     */
    public Map<String, List<Map.Entry<String, Integer>>> sortStationFlow() {
        Map<String, List<Map.Entry<String, Integer>>> sortedFlow = new HashMap<>();
        for (Map.Entry<String, Map<String, Integer>> entry : stationFlow.entrySet()) {
            List<Map.Entry<String, Integer>> sortedList = new ArrayList<>(entry.getValue().entrySet());
            sortedList.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue()));
            sortedFlow.put(entry.getKey(), sortedList);
        }
        return sortedFlow;
        //station
    }

    /**
     * Displays the paths of articles processed by the workstations.
     *
     * @param items the list of items to display paths for
     */
    /**
     * displayArticlePaths Complexity: O(n log(n))
     */
    public void displayArticlePaths(List<ItemOld> items) {
        Set<String> uniquePaths = new HashSet<>();
        List<String> paths = new ArrayList<>();
        for (ItemOld item : items) {
            String path = String.format("Article %s processed by the workstations: %s", item.getIdItem(), item.getOperations());
            if (uniquePaths.add(path)) {
                paths.add(path);
            }
        }
        paths.sort(Comparator.comparingInt(path -> Integer.parseInt(path.split(" ")[1])));
        for (String path : paths) {
            System.out.println(path);
        }
    }

    /**
     * Displays the station flow in a readable format.
     *
     * @param sortedFlow the sorted station flow map to display
     */
    /**
     * displayStationFlow Complexity: O(s)
     */
    public void displayStationFlow(Map<String, List<Map.Entry<String, Integer>>> sortedFlow) {
        for (Map.Entry<String, List<Map.Entry<String, Integer>>> entry : sortedFlow.entrySet()) {
            System.out.print(entry.getKey() + " : [");
            List<Map.Entry<String, Integer>> transitions = entry.getValue();
            for (int i = 0; i < transitions.size(); i++) {
                Map.Entry<String, Integer> transition = transitions.get(i);
                System.out.print("(" + transition.getKey() + "," + transition.getValue() + ")");
                if (i < transitions.size() - 1) {
                    System.out.print(" | ");
                }
            }
            System.out.println("]");
        }
    }

    /**
     * Analyzes the flow from the given ProductionSimulator instance.
     *
     * @param simulator the ProductionSimulator instance to analyze
     */
    /**
     * analyzeFlowFromSimulator Complexity: O(n * m + s log(s) + n log(n))=O(n*m)
     */
    public void analyzeFlowFromSimulator(ProductionSimulator simulator) {
        generateStationFlow(simulator.getItems());
        Map<String, List<Map.Entry<String, Integer>>> sortedFlow = sortStationFlow();
        displayArticlePaths(simulator.getItems());
        displayStationFlow(sortedFlow);
    }
}