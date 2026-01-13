package org.example;

import org.example.graph.Graph;
import org.example.pertcpm.Activity;
import org.example.pertcpm.GraphController;
import org.example.pertcpm.map.MapGraph;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public class SimulateProjectDelays {

    private final GraphController controller;

    public SimulateProjectDelays(GraphController controller) {
        this.controller = controller;
    }

    public void simulateDelay(String activityId, int delay) {
        MapGraph<Activity, Void> graph = (MapGraph<Activity, Void>) controller.getGraph();
        for (Activity activity : graph.vertices()) {
            if (activity.getId().equals(activityId)) {
                activity.setDuration(activity.getDuration() + delay);
                break;
            }
        }
        Map<Activity, EarliestAndLatestTimes.Times> times = controller.calculateActivityTimes();

        List<Activity> criticalPath = EarliestAndLatestTimes.identifyCriticalPath(times);
        int totalDuration = EarliestAndLatestTimes.getTotalProjectDuration(times);

        Map<Activity, Integer> slackTimes = controller.calculateSlackTimes();

        System.out.println("=== Updated Project Schedule ===");
        System.out.println("\nCritical Path:");
        for (Activity activity : criticalPath) {
            EarliestAndLatestTimes.Times time = times.get(activity);

            // Verifica se o ID da atividade no caminho crítico está no mapa
            if (times.containsKey(activity) && time != null) {
                System.out.println("Activity ID: " + activity.getId());
            }
        }
        System.out.println("Total Project Duration: " + totalDuration);
        System.out.println("Slack Times: ");
        for (Map.Entry<Activity, Integer> entry : slackTimes.entrySet()) {
            Activity activity = entry.getKey();
            int slack = entry.getValue();
            System.out.printf("Activity: %s, Slack: %d\n", activity.getId(), slack);
        }
    }

}







