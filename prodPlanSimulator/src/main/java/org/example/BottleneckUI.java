package org.example;

import org.example.BottleneckActivities;
import org.example.pertcpm.Edge;
import org.example.pertcpm.GraphController;
import org.example.pertcpm.map.MapGraph;
import org.example.pertcpm.Activity;

import java.util.Collection;
import java.util.List;

public class BottleneckUI {

    private final GraphController controller;

    public BottleneckUI(GraphController controller) {
        this.controller = controller;
    }

    public void displayBottlenecks() {
        // Ensure that the graph is loaded
        MapGraph<Activity, Void> graph = (MapGraph<Activity, Void>) controller.getGraph();

        // Identify and display bottlenecks using BottleneckActivities
        List<Activity> bottlenecks = BottleneckActivities.identifyBottlenecks(graph);

        // Print the bottlenecks in a readable format
        System.out.println("=== Bottleneck Activities (in descending order) ===");
        for (int i = 0; i < bottlenecks.size(); i++) {
            Activity activity = bottlenecks.get(i);
            Collection<Edge<Activity, Void>> incomingEdges = graph.incomingEdges(activity);
            Collection<Edge<Activity, Void>> outgoingEdges = graph.outgoingEdges(activity);

            System.out.printf("%d. Activity: %s\n   Description: %s\n   Duration: %d\n   Dependencies: \n",
                    i + 1, activity.getId(), activity.getDescription(), activity.getDuration());

            if (incomingEdges != null) {
                System.out.println("     - Incoming Dependencies:");
                for (Edge<Activity, Void> edge : incomingEdges) {
                    System.out.printf("       * %s\n", edge.getVOrig().getId());
                }
            } else {
                System.out.println("     - No incoming dependencies.");
            }

            if (outgoingEdges != null) {
                System.out.println("     - Outgoing Dependencies:");
                for (Edge<Activity, Void> edge : outgoingEdges) {
                    System.out.printf("       * %s\n", edge.getVDest().getId());
                }
            } else {
                System.out.println("     - No outgoing dependencies.");
            }

            System.out.println();
        }
    }
}







