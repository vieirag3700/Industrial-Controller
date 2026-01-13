/*package test;

import org.example.SimulateProjectDelays;
import org.example.graph.Graph;
import org.example.pertcpm.Activity;
import org.example.pertcpm.GraphController;
import org.example.EarliestAndLatestTimes;
import org.example.pertcpm.map.MapGraph;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SimulateProjectDelaysTest {

    private GraphController controller;
    private MapGraph<Activity, Void> graph;
    private SimulateProjectDelays simulateProjectDelays;

    @BeforeEach
    void setUp() {
        // Manually create a GraphController and MapGraph without Mockito
        controller = GraphController.getInstance(); // Using Singleton instance
        graph = new MapGraph<>(true);

        simulateProjectDelays = new SimulateProjectDelays(controller);
    }

    @Test
    void simulateDelay_shouldUpdateActivityDurationAndPrintUpdatedSchedule() {
        // Arrange
        String activityId = "A1";
        int delay = 5;

        // Create some sample activities
        Activity activity1 = new Activity("A1", "Task 1", 10, 100.0);
        Activity activity2 = new Activity("A2", "Task 2", 20, 200.0);

        // Add activities to the graph
        graph.addVertex(activity1);
        graph.addVertex(activity2);

        // Manually set the activity times
        Map<Activity, EarliestAndLatestTimes.Times> times = new HashMap<>();
        times.put(activity1, new EarliestAndLatestTimes.Times(0, 10, 0, 15));  // ES=0, EF=10, LS=0, LF=15
        times.put(activity2, new EarliestAndLatestTimes.Times(10, 30, 10, 35)); // ES=10, EF=30, LS=10, LF=35
        controller.setGraph(graph);

        // Act: Simulate delay for activity "A1"
        simulateProjectDelays.simulateDelay(activityId, delay);

        // Assert: After delay, the duration of activity1 should be updated to 15
        assertEquals(15, activity1.getDuration()); // Verify duration was updated
    }

    @Test
    void simulateDelay_shouldHandleNonExistentActivityId() {
        // Arrange
        String activityId = "A3"; // Non-existent activity ID
        int delay = 5;

        // Create some sample activities
        Activity activity1 = new Activity("A1", "Task 1", 10, 100.0);
        Activity activity2 = new Activity("A2", "Task 2", 20, 200.0);

        // Add activities to the graph
        graph.addVertex(activity1);
        graph.addVertex(activity2);

        // Manually set the activity times
        Map<Activity, EarliestAndLatestTimes.Times> times = new HashMap<>();
        times.put(activity1, new EarliestAndLatestTimes.Times(0, 10, 0, 15));  // ES=0, EF=10, LS=0, LF=15
        times.put(activity2, new EarliestAndLatestTimes.Times(10, 30, 10, 35)); // ES=10, EF=30, LS=10, LF=35
        controller.setGraph(graph);

        // Act: Simulate delay for a non-existent activity "A3"
        simulateProjectDelays.simulateDelay(activityId, delay);

        // Assert: No changes should occur to activity1 or activity2
        assertEquals(10, activity1.getDuration()); // Verify activity1 duration unchanged
        assertEquals(20, activity2.getDuration()); // Verify activity2 duration unchanged
    }

    @Test
    void simulateDelay_shouldHandleEmptyGraph() {
        // Arrange
        String activityId = "A1"; // Non-existent ID
        int delay = 5;

        // Create an empty graph
        graph = new MapGraph<>(true);
        controller.setGraph(graph);

        // Act: Simulate delay for activity "A1" in an empty graph
        simulateProjectDelays.simulateDelay(activityId, delay);

        // Assert: No changes should happen since the graph is empty
        assertEquals(0, graph.vertices().size());  // Verify no activities exist in the graph
    }
}
*/