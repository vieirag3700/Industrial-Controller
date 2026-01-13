package test;

import org.example.graph.Graph;
import org.example.pertcpm.DetectDependencies;
import org.example.pertcpm.map.MapGraph;
import org.example.pertcpm.Activity;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for DetectDependencies.
 */
public class DetectDependenciesTest {

    /**
     * Helper method to create an activity with specified parameters.
     */
    private Activity createActivity(String id, String name, int duration, double cost) {
        return new Activity(id, name, duration, cost);
    }

    /**
     * Test case: No cycle in the graph.
     */
    @Test
    void testDetectCircularDependencies_NoCycle() {
        // Arrange
        MapGraph<Activity, Integer> graph = new MapGraph<>(true);

        Activity a1 = createActivity("A1", "Activity1", 20, 25.0);
        Activity a2 = createActivity("A2", "Activity2", 15, 15.0);
        Activity a3 = createActivity("A3", "Activity3", 10, 10.0);

        graph.addVertex(a1);
        graph.addVertex(a2);
        graph.addVertex(a3);

        graph.addEdge(a1, a2, 1);
        graph.addEdge(a2, a3, 1);

        // Act
        boolean hasCycle = DetectDependencies.detectCircularDependencies(graph);

        // Assert
        assertFalse(hasCycle, "Graph without cycles should return false.");
    }

    /**
     * Test case: Simple cycle in the graph.
     */
    @Test
    void testDetectCircularDependencies_SimpleCycle() {
        // Arrange
        MapGraph<Activity, Integer> graph = new MapGraph<>(true);

        Activity a1 = createActivity("A1", "Activity1", 20, 25.0);
        Activity a2 = createActivity("A2", "Activity2", 15, 15.0);

        graph.addVertex(a1);
        graph.addVertex(a2);

        graph.addEdge(a1, a2, 1);
        graph.addEdge(a2, a1, 1);

        // Act
        boolean hasCycle = DetectDependencies.detectCircularDependencies(graph);

        // Assert
        assertTrue(hasCycle, "Graph with a simple cycle should return true.");
    }

    /**
     * Test case: Complex cycle in the graph.
     */
    @Test
    void testDetectCircularDependencies_ComplexCycle() {
        // Arrange
        MapGraph<Activity, Integer> graph = new MapGraph<>(true);

        Activity a1 = createActivity("A1", "Activity1", 20, 25.0);
        Activity a2 = createActivity("A2", "Activity2", 15, 15.0);
        Activity a3 = createActivity("A3", "Activity3", 10, 10.0);
        Activity a4 = createActivity("A4", "Activity4", 5, 5.0);

        graph.addVertex(a1);
        graph.addVertex(a2);
        graph.addVertex(a3);
        graph.addVertex(a4);

        graph.addEdge(a1, a2, 1);
        graph.addEdge(a2, a3, 1);
        graph.addEdge(a3, a4, 1);
        graph.addEdge(a4, a1, 1);

        // Act
        boolean hasCycle = DetectDependencies.detectCircularDependencies(graph);

        // Assert
        assertTrue(hasCycle, "Graph with a complex cycle should return true.");
    }

    /**
     * Test case: Graph with multiple disconnected components, one with a cycle.
     */
    @Test
    void testDetectCircularDependencies_MultipleComponents() {
        // Arrange
        MapGraph<Activity, Integer> graph = new MapGraph<>(true);

        Activity a1 = createActivity("A1", "Activity1", 20, 25.0);
        Activity a2 = createActivity("A2", "Activity2", 15, 15.0);
        Activity a3 = createActivity("A3", "Activity3", 10, 10.0);
        Activity a4 = createActivity("A4", "Activity4", 5, 5.0);

        graph.addVertex(a1);
        graph.addVertex(a2);
        graph.addVertex(a3);
        graph.addVertex(a4);

        graph.addEdge(a1, a2, 1);
        graph.addEdge(a3, a4, 1);
        graph.addEdge(a4, a3, 1);

        // Act
        boolean hasCycle = DetectDependencies.detectCircularDependencies(graph);

        // Assert
        assertTrue(hasCycle, "Graph with a cycle in one component should return true.");
    }

    /**
     * Test case: Disconnected graph with no cycles.
     */
    @Test
    void testDetectCircularDependencies_DisconnectedGraph() {
        // Arrange
        MapGraph<Activity, Integer> graph = new MapGraph<>(true);

        Activity a1 = createActivity("A1", "Activity1", 20, 25.0);
        Activity a2 = createActivity("A2", "Activity2", 15, 15.0);
        Activity a3 = createActivity("A3", "Activity3", 10, 10.0);

        graph.addVertex(a1);
        graph.addVertex(a2);
        graph.addVertex(a3);

        // Act
        boolean hasCycle = DetectDependencies.detectCircularDependencies(graph);

        // Assert
        assertFalse(hasCycle, "Disconnected graph without cycles should return false.");
    }
}
