package org.example;

import org.example.pertcpm.Activity;
import org.example.pertcpm.GraphController;

import java.util.Map;
import java.util.List;
/**
 * The {@code CalculateTimesUI} class is responsible for running the user interface
 * to calculate the earliest and latest times of activities in a project graph.
 * It uses a {@link GraphController} to manage graph operations and calculate
 * the necessary times for project management.
 */
public class CalculateTimesUI implements Runnable {

    private final GraphController controller;
    /**
     * Constructs a {@code CalculateTimesUI} with the specified {@link GraphController}.
     *
     * @param controller the {@link GraphController} used to manage the graph operations
     */
    public CalculateTimesUI(GraphController controller) {
        this.controller = controller;
    }
    /**
     * Runs the calculation of earliest and latest times for activities in the project graph.
     * It displays the results in a topological order.
     */
    @Override
    public void run() {
        System.out.println("\n--- USEI20 - Calculate Earliest and Latest Times --------------------------");


        Map<Activity, EarliestAndLatestTimes.Times> times = controller.calculateActivityTimes();
        List<Activity> topologicalOrder = TopologicalSort.sort(controller.getGraph());

        System.out.println("Activity Times (Topological Order):");
        for (Activity activity : topologicalOrder) {
            EarliestAndLatestTimes.Times time = times.get(activity);
            System.out.printf("Activity ID: %s, %s%n", activity.getId(), time);
        }
    }
}

