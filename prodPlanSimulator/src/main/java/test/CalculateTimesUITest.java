package test;

import org.example.CalculateTimesUI;
import org.example.pertcpm.Activity;
import org.example.pertcpm.GraphController;
import org.example.pertcpm.map.MapGraph;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

public class CalculateTimesUITest {

    private GraphController controller;

    @BeforeEach
    void setUp() {
        controller = GraphController.getInstance();
        controller.setGraph(new MapGraph<>(true));

        // Create and add activities to the graph
        Activity activity1 = new Activity("1", "Start Activity", 5, 100.0);
        Activity activity2 = new Activity("2", "Intermediate Activity", 3, 50.0);
        Activity activity3 = new Activity("3", "Final Activity", 2, 30.0);

        controller.getGraph().addVertex(activity1);
        controller.getGraph().addVertex(activity2);
        controller.getGraph().addVertex(activity3);

        controller.getGraph().addEdge(activity1, activity2, null);
        controller.getGraph().addEdge(activity2, activity3, null);

        // Set up times for activities manually
        activity1.setEs(0);
        activity1.setEf(5);
        activity2.setEs(5);
        activity2.setEf(8);
        activity3.setEs(8);
        activity3.setEf(10);
    }

    @Test
    void testRun() {
        // Capture console output
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        // Run the UI
        CalculateTimesUI ui = new CalculateTimesUI(controller);
        ui.run();

        // Verify output
        String output = outputStream.toString();
        assertTrue(output.contains("Activity Times (Topological Order):"));
        assertTrue(output.contains("Activity ID: 1"));
        assertTrue(output.contains("Activity ID: 2"));
        assertTrue(output.contains("Activity ID: 3"));

        // Restore original System.out
        System.setOut(System.out);
    }
}

