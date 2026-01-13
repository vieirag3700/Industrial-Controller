package org.example;

import org.example.pertcpm.map.MapGraph;

import java.util.*;

public class BottleneckActivities {

    public static <V, E> Map<V, Integer> calculateInDegrees(MapGraph<V, E> graph) {
        Map<V, Integer> inDegrees = new HashMap<>();
        for (V vertex : graph.vertices()) {
            inDegrees.put(vertex, graph.inDegree(vertex));
        }
        return inDegrees;
    }

    public static <V, E> Map<V, Integer> calculateOutDegrees(MapGraph<V, E> graph) {
        Map<V, Integer> outDegrees = new HashMap<>();
        for (V vertex : graph.vertices()) {
            outDegrees.put(vertex, graph.outDegree(vertex));
        }
        return outDegrees;
    }

    public static <V, E> List<V> identifyBottlenecks(MapGraph<V, E> graph) {
        Map<V, Integer> inDegrees = calculateInDegrees(graph);
        Map<V, Integer> outDegrees = calculateOutDegrees(graph);

        // Combine in-degrees and out-degrees
        Map<V, Integer> totalDegrees = new HashMap<>();
        for (V vertex : graph.vertices()) {
            totalDegrees.put(vertex, inDegrees.get(vertex) + outDegrees.get(vertex));
        }

        // Sort vertices by total degree in descending order
        List<Map.Entry<V, Integer>> entryList = new ArrayList<>(totalDegrees.entrySet());
        entryList.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue()));

        // Extract the sorted vertices
        List<V> bottlenecks = new ArrayList<>();
        for (Map.Entry<V, Integer> entry : entryList) {
            bottlenecks.add(entry.getKey());
        }
        return bottlenecks;
    }
}
