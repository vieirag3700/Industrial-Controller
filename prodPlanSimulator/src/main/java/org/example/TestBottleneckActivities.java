package org.example;

import org.example.pertcpm.map.MapGraph;

import java.util.List;

public class TestBottleneckActivities {
    public static void main(String[] args) {
        MapGraph<String, Integer> graph = new MapGraph<>(false);

        // Add vertices
        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");
        graph.addVertex("D");

        // Add edges
        graph.addEdge("A", "B", 1);
        graph.addEdge("A", "C", 1);
        graph.addEdge("B", "C", 1);
        graph.addEdge("C", "D", 1);

        // Identify bottlenecks
        List<String> bottlenecks = BottleneckActivities.identifyBottlenecks(graph);

        // Output bottlenecks
        System.out.println("Bottleneck Activities: " + bottlenecks);
    }
}
