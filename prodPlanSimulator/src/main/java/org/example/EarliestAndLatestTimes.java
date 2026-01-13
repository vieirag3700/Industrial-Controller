package org.example;

import org.example.graph.Graph;
import org.example.pertcpm.Activity;

import java.util.*;
/**
 * The {@code EarliestAndLatestTimes} class provides methods to calculate the
 * earliest and latest start and finish times for activities in a project graph.
 * It also identifies the critical path and calculates the total project duration.
 */
public class EarliestAndLatestTimes {
    /**
     * Calculates the earliest and latest start and finish times for each activity in the given graph.
     *
     * @param graph the project graph containing activities and dependencies
     * @return a map of activities to their respective times
     */
    public static Map<Activity, Times> calculateTimes(Graph<Activity, Void> graph) {
        List<Activity> topologicalOrder = TopologicalSort.sort(graph);
        Map<Activity, Integer> earliestStart = new HashMap<>();
        Map<Activity, Integer> latestFinish = new HashMap<>();

        // Initialize ES and LF
        for (Activity activity : graph.vertices()) {
            earliestStart.put(activity, 0);
            latestFinish.put(activity, Integer.MAX_VALUE);
        }

        // Forward Pass
        for (Activity activity : topologicalOrder) {
            int es = earliestStart.get(activity);
            int ef = es + activity.getDuration();
            for (Activity successor : graph.adjVertices(activity)) {
                earliestStart.put(successor, Math.max(earliestStart.get(successor), ef));
            }
        }

        // Get the project's maximum finish time
        int projectFinishTime = 0;
        for (Activity activity : topologicalOrder) {
            int ef = earliestStart.get(activity) + activity.getDuration();
            projectFinishTime = Math.max(projectFinishTime, ef);
        }

        // Initialize LF for activities with no successors
        for (Activity activity : graph.vertices()) {
            if (graph.adjVertices(activity).isEmpty()) {
                latestFinish.put(activity, projectFinishTime);
            }
        }

        // Backward Pass
        ListIterator<Activity> reverseOrder = topologicalOrder.listIterator(topologicalOrder.size());
        while (reverseOrder.hasPrevious()) {
            Activity activity = reverseOrder.previous();
            int lf = latestFinish.get(activity);
            int ls = lf - activity.getDuration();
            for (Activity predecessor : getIncomingVertices(graph, activity)) {
                latestFinish.put(predecessor, Math.min(latestFinish.get(predecessor), ls));
            }
        }

        Map<Activity, Times> result = new HashMap<>();
        for (Activity activity : graph.vertices()) {
            int es = earliestStart.get(activity);
            int ef = es + activity.getDuration();
            int ls = latestFinish.get(activity) - activity.getDuration();
            int lf = latestFinish.get(activity);
            result.put(activity, new Times(es, ef, ls, lf));
        }

        return result;
    }
    /**
     * Identifies the incoming vertices (predecessors) of the given vertex in the graph.
     *
     * @param graph the graph containing the vertices
     * @param vertex the vertex for which incoming vertices are to be identified
     * @return a list of incoming vertices
     */
    private static <V> List<V> getIncomingVertices(Graph<V, Void> graph, V vertex) {
        List<V> incoming = new ArrayList<>();
        for (V potentialPredecessor : graph.vertices()) {
            if (graph.adjVertices(potentialPredecessor).contains(vertex)) {
                incoming.add(potentialPredecessor);
            }
        }
        return incoming;
    }
    /**
     * The {@code Times} class represents the earliest and latest start and finish times for an activity.
     */
    public static class Times {
        public final int earliestStart;
        private final int earliestFinish;
        public final int latestStart;
        private final int latestFinish;
        /**
         * Constructs a {@code Times} object with the specified earliest and latest times.
         *
         * @param es the earliest start time
         * @param ef the earliest finish time
         * @param ls the latest start time
         * @param lf the latest finish time
         */
        public Times(int es, int ef, int ls, int lf) {
            this.earliestStart = es;
            this.earliestFinish = ef;
            this.latestStart = ls;
            this.latestFinish = lf;
        }

        public int getEs() {
            return earliestStart;
        }

        public int getEf() {
            return earliestFinish;
        }

        public int getLs() {
            return latestStart;
        }

        public int getLf() {
            return latestFinish;
        }

        @Override
        public String toString() {
            return String.format("ES: %d, EF: %d, LS: %d, LF: %d", earliestStart, earliestFinish, latestStart, latestFinish);
        }
    }
    /**
     * Identifies the critical path in the project based on the calculated times.
     * Critical activities are those where the earliest start equals the latest start.
     *
     * @param times a map of activities to their respective times
     * @return a list of activities on the critical path
     */
    public static List<Activity> identifyCriticalPath(Map<Activity, EarliestAndLatestTimes.Times> times) {
        List<Activity> criticalPath = new ArrayList<>();

        for (Map.Entry<Activity, EarliestAndLatestTimes.Times> entry : times.entrySet()) {
            Activity activity = entry.getKey();
            EarliestAndLatestTimes.Times time = entry.getValue();

            if (time.getEs() == time.getLs()) { // Critical activities: ES == LS
                criticalPath.add(activity);
            }
        }

        return criticalPath;
    }

    /**
     * Calculates the total duration of the project based on the maximum earliest finish time of all activities.
     *
     * @param times a map of activities to their respective times
     * @return the total project duration
     */
    public static int getTotalProjectDuration(Map<Activity, EarliestAndLatestTimes.Times> times) {
        int maxDuration = 0;
        for (Map.Entry<Activity, EarliestAndLatestTimes.Times> entry : times.entrySet()) {
            Activity activity = entry.getKey();
            EarliestAndLatestTimes.Times time = entry.getValue();

            maxDuration = Math.max(maxDuration, time.getEf()); // Project duration is the max EF
        }
        return maxDuration;
    }
}
