package test;

import org.example.TopologicalSort;
import org.example.pertcpm.Activity;
import org.example.pertcpm.map.MapGraph;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TopologicalSortTest {

    private MapGraph<Activity, Void> graph;

    @BeforeEach
    void setUp() {
        graph = new MapGraph<>(true);
    }

    @Test
    void testTopologicalSortSimpleDAG() {
        Activity activity1 = new Activity("1", "Start Activity", 5, 100.0);
        Activity activity2 = new Activity("2", "Intermediate Activity", 3, 50.0);
        Activity activity3 = new Activity("3", "Final Activity", 2, 30.0);

        graph.addVertex(activity1);
        graph.addVertex(activity2);
        graph.addVertex(activity3);

        graph.addEdge(activity1, activity2, null);
        graph.addEdge(activity2, activity3, null);

        List<Activity> sortedList = TopologicalSort.sort(graph);

        assertNotNull(sortedList);
        assertEquals(3, sortedList.size());
        assertEquals(activity1, sortedList.get(0));
        assertEquals(activity2, sortedList.get(1));
        assertEquals(activity3, sortedList.get(2));
    }

    @Test
    void testTopologicalSortComplexDAG() {
        Activity activity1 = new Activity("1", "Activity 1", 5, 100.0);
        Activity activity2 = new Activity("2", "Activity 2", 3, 50.0);
        Activity activity3 = new Activity("3", "Activity 3", 2, 30.0);
        Activity activity4 = new Activity("4", "Activity 4", 4, 70.0);

        graph.addVertex(activity1);
        graph.addVertex(activity2);
        graph.addVertex(activity3);
        graph.addVertex(activity4);

        graph.addEdge(activity1, activity2, null);
        graph.addEdge(activity1, activity3, null);
        graph.addEdge(activity3, activity4, null);
        graph.addEdge(activity2, activity4, null);

        List<Activity> sortedList = TopologicalSort.sort(graph);

        assertNotNull(sortedList);
        assertEquals(4, sortedList.size());
        assertTrue(sortedList.indexOf(activity1) < sortedList.indexOf(activity2));
        assertTrue(sortedList.indexOf(activity1) < sortedList.indexOf(activity3));
        assertTrue(sortedList.indexOf(activity3) < sortedList.indexOf(activity4));
        assertTrue(sortedList.indexOf(activity2) < sortedList.indexOf(activity4));
    }

    @Test
    void testTopologicalSortWithCycle() {
        Activity activity1 = new Activity("1", "Activity 1", 5, 100.0);
        Activity activity2 = new Activity("2", "Activity 2", 3, 50.0);
        Activity activity3 = new Activity("3", "Activity 3", 2, 30.0);

        graph.addVertex(activity1);
        graph.addVertex(activity2);
        graph.addVertex(activity3);

        graph.addEdge(activity1, activity2, null);
        graph.addEdge(activity2, activity3, null);
        graph.addEdge(activity3, activity1, null); // Introduce cycle

        assertThrows(IllegalStateException.class, () -> TopologicalSort.sort(graph),
                "Expected an IllegalStateException due to cycle in the graph.");
    }
}

