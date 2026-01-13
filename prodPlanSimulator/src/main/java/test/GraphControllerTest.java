package test;
import org.example.pertcpm.Activity;
import org.example.pertcpm.GraphController;
import org.example.pertcpm.map.MapGraph;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;


import static org.junit.jupiter.api.Assertions.*;

public class GraphControllerTest {

    private GraphController controller;

    @BeforeEach
    public void setUp() {
        controller = GraphController.getInstance();
        controller.setGraph(new MapGraph<>(true));
    }

    @Test
    public void testLoadCSVFiles() throws IOException {
        String activitiesFilePath = "../prodPlanSimulator/src/main/java/org/example/pertcpm/small_project.csv";
        controller.loadCSVFiles(activitiesFilePath);
        assertNotNull(controller.getGraph(), "Graph should be loaded from CSV file");
    }

    @Test
    public void testDetectCircularDependencies_NoCycle() {
        Activity activity1 = new Activity("1", "Activity 1", 5, 100.0);
        Activity activity2 = new Activity("2", "Activity 2", 3, 50.0);
        Activity activity3 = new Activity("3", "Activity 3", 2, 30.0);

        controller.getGraph().addVertex(activity1);
        controller.getGraph().addVertex(activity2);
        controller.getGraph().addVertex(activity3);

        controller.getGraph().addEdge(activity1, activity2, null);
        controller.getGraph().addEdge(activity2, activity3, null);

        assertFalse(controller.detectCircularDependencies(), "No cycle should be detected");
    }

    @Test
    public void testDetectCircularDependencies_WithCycle() {
        Activity activity1 = new Activity("1", "Activity 1", 5, 100.0);
        Activity activity2 = new Activity("2", "Activity 2", 3, 50.0);
        Activity activity3 = new Activity("3", "Activity 3", 2, 30.0);

        controller.getGraph().addVertex(activity1);
        controller.getGraph().addVertex(activity2);
        controller.getGraph().addVertex(activity3);

        controller.getGraph().addEdge(activity1, activity2, null);
        controller.getGraph().addEdge(activity2, activity3, null);
        controller.getGraph().addEdge(activity3, activity1, null);

        assertTrue(controller.detectCircularDependencies(), "A cycle should be detected");
    }

    @Test
    public void testComplexGraph() {
        Activity activity1 = new Activity("1", "Activity 1", 5, 100.0);
        Activity activity2 = new Activity("2", "Activity 2", 3, 50.0);
        Activity activity3 = new Activity("3", "Activity 3", 2, 30.0);
        Activity activity4 = new Activity("4", "Activity 4", 4, 70.0);
        Activity activity5 = new Activity("5", "Activity 5", 6, 90.0);
        Activity activity6 = new Activity("6", "Activity 6", 1, 20.0);

        controller.getGraph().addVertex(activity1);
        controller.getGraph().addVertex(activity2);
        controller.getGraph().addVertex(activity3);
        controller.getGraph().addVertex(activity4);
        controller.getGraph().addVertex(activity5);
        controller.getGraph().addVertex(activity6);

        controller.getGraph().addEdge(activity1, activity2, null);
        controller.getGraph().addEdge(activity1, activity3, null);
        controller.getGraph().addEdge(activity2, activity4, null);
        controller.getGraph().addEdge(activity3, activity4, null);
        controller.getGraph().addEdge(activity4, activity5, null);
        controller.getGraph().addEdge(activity5, activity6, null);

        assertFalse(controller.detectCircularDependencies(), "No cycle should be detected");
    }
}