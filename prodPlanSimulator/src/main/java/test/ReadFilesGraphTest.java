package test;

import org.example.ReadFiles;
import org.example.ReadFilesGraph;
import org.example.pertcpm.Activity;

import org.example.pertcpm.map.MapGraph;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class ReadFilesGraphTest {

    private static final String BASE_PATH = "src/test/resources/";

    @BeforeEach
    public void setup() throws IOException {
        Files.createDirectories(Path.of(BASE_PATH));

        // Create CSV files for tests
        createCSVFile("valid_activities.csv", """
                ActivKey,descr,duration,duration-unit,tot-cost,predecessors
                A,Start,5,days,1000,
                B,Task 1,10,days,2000,A
                C,Task 2,15,days,1500,B
                """);

        createCSVFile("invalid_line_activities.csv", """
                ActivKey,descr,duration,duration-unit,tot-cost,predecessors
                A,Start,5,days,1000,
                X,,,,
                B,Task 1,10,days,2000,A
                """);

        createCSVFile("invalid_dependency_activities.csv", """
                ActivKey,descr,duration,duration-unit,tot-cost,predecessors
                A,Start,5,days,1000,
                B,Task 1,10,days,2000,X
                """);

        createCSVFile("missing_fields_activities.csv", """
                ActivKey,descr,duration,duration-unit,tot-cost,predecessors
                A,Start,5,days,1000,
                X,,,,
                """);

        createCSVFile("circular_dependency_activities.csv", """
                ActivKey,descr,duration,duration-unit,tot-cost,predecessors
                A,Start,5,days,1000,B
                B,Task 1,10,days,2000,A
                """);
    }

    private void createCSVFile(String fileName, String content) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(BASE_PATH + fileName))) {
            writer.print(content);
        }
    }

    @Test
    public void testLoadGraph_ValidCSV() throws IOException {
        MapGraph<Activity, Void> graph = ReadFilesGraph.loadGraphFromCSV(BASE_PATH + "valid_activities.csv");

        // Verify vertices
        assertEquals(3, graph.numVertices(), "Graph should have 3 vertices");
        assertTrue(graph.vertices().stream().anyMatch(activity -> activity.getId().equals("A")));
        assertTrue(graph.vertices().stream().anyMatch(activity -> activity.getId().equals("B")));
        assertTrue(graph.vertices().stream().anyMatch(activity -> activity.getId().equals("C")));

        // Verify connections
        Activity vertexA = graph.vertices().stream().filter(activity -> activity.getId().equals("A")).findFirst().orElse(null);
        Activity vertexB = graph.vertices().stream().filter(activity -> activity.getId().equals("B")).findFirst().orElse(null);
        Activity vertexC = graph.vertices().stream().filter(activity -> activity.getId().equals("C")).findFirst().orElse(null);

        assertNotNull(vertexA, "Vertex A should exist");
        assertNotNull(vertexB, "Vertex B should exist");
        assertNotNull(vertexC, "Vertex C should exist");

        assertTrue(graph.adjVertices(vertexA).contains(vertexB), "A should connect to B");
        assertTrue(graph.adjVertices(vertexB).contains(vertexC), "B should connect to C");

        // Verify total edges
        assertEquals(2, graph.numEdges(), "Graph should have 2 edges");
    }

    @Test
    public void testLoadGraph_InvalidCSVLine() throws IOException {
        MapGraph<Activity, Void> graph = ReadFilesGraph.loadGraphFromCSV(BASE_PATH + "invalid_line_activities.csv");

        // Verify valid vertices were loaded
        assertEquals(2, graph.numVertices(), "Graph should have 2 valid vertices");

        Activity vertexA = graph.vertices().stream().filter(activity -> activity.getId().equals("A")).findFirst().orElse(null);
        assertNotNull(vertexA, "Vertex A should exist");

        Activity vertexB = graph.vertices().stream().filter(activity -> activity.getId().equals("B")).findFirst().orElse(null);
        assertNotNull(vertexB, "Vertex B should exist");

        // Verify valid connections were loaded
        assertTrue(graph.adjVertices(vertexA).contains(vertexB), "A should connect to B");
    }

    @Test
    public void testLoadGraph_InvalidDependency() throws IOException {
        MapGraph<Activity, Void> graph = ReadFilesGraph.loadGraphFromCSV(BASE_PATH + "invalid_dependency_activities.csv");

        // Verify vertices
        assertEquals(2, graph.numVertices(), "Graph should have 2 vertices");

        Activity vertexA = graph.vertices().stream().filter(activity -> activity.getId().equals("A")).findFirst().orElse(null);
        Activity vertexB = graph.vertices().stream().filter(activity -> activity.getId().equals("B")).findFirst().orElse(null);

        assertNotNull(vertexA, "Vertex A should exist");
        assertNotNull(vertexB, "Vertex B should exist");

        // Verify invalid dependency was not loaded
        assertTrue(graph.adjVertices(vertexA).isEmpty(), "Vertex A should have no outgoing edges");
    }

    @Test
    public void testLoadGraph_CircularDependency() throws IOException {
        MapGraph<Activity, Void> graph = ReadFilesGraph.loadGraphFromCSV(BASE_PATH + "circular_dependency_activities.csv");

        // Verify vertices were loaded correctly
        assertEquals(2, graph.numVertices(), "Graph should have 2 vertices");

        Activity vertexA = graph.vertices().stream()
                .filter(activity -> activity.getId().equals("A"))
                .findFirst()
                .orElse(null);

        Activity vertexB = graph.vertices().stream()
                .filter(activity -> activity.getId().equals("B"))
                .findFirst()
                .orElse(null);

        assertNotNull(vertexA, "Vertex A should exist");
        assertNotNull(vertexB, "Vertex B should exist");

        // Verify bidirectional connections for circular dependency
        assertTrue(graph.adjVertices(vertexA).contains(vertexB), "A should connect to B");
        assertTrue(graph.adjVertices(vertexB).contains(vertexA), "B should connect to A");
    }

}