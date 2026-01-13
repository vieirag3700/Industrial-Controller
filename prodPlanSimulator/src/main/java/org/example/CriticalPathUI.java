package org.example;

import org.example.pertcpm.Activity;
import org.example.pertcpm.GraphController;

import java.util.List;
import java.util.Map;

public class CriticalPathUI {
    private final GraphController controller;

    public CriticalPathUI(GraphController controller) {
        this.controller = controller;
    }

    public void run() {
        System.out.println("\n--- USEI22 - Calculate Critical Path and Project Duration -----------------------");

        // Calculating times for all activities
        Map<Activity, EarliestAndLatestTimes.Times> times = controller.calculateActivityTimes();



        // Calculate total project duration
        int totalDuration = EarliestAndLatestTimes.getTotalProjectDuration(times);
        System.out.println("\nTotal Project Duration: " + totalDuration);

        // Identify and display critical path
        List<Activity> criticalPath = EarliestAndLatestTimes.identifyCriticalPath(times);
        System.out.println("\nCritical Path:");
        for (Activity activity : criticalPath) {
            EarliestAndLatestTimes.Times time = times.get(activity);

            // Verifica se o ID da atividade no caminho crítico está no mapa
            if (times.containsKey(activity) && time != null) {
                System.out.println("Activity ID: " + activity.getId());
                System.out.println("Earliest Start: " + time.getEs());
                System.out.println("Earliest Finish: " + time.getEf());
                System.out.println("Latest Start: " + time.getLs());
                System.out.println("Latest Finish: " + time.getLf());
            }
        }
    }
}
