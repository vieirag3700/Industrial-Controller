package test;

import org.example.BottleneckActivities;
import org.example.pertcpm.map.MapGraph;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class BottleneckActivitiesTest {

    private MapGraph<String, Integer> graph;

    @BeforeEach
    void setUp() {
        graph = new MapGraph<>(true); // Assuming directed graph

        // Add vertices
        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");
        graph.addVertex("D");

        // Add edges with weights
        graph.addEdge("A", "B", 1);
        graph.addEdge("B", "C", 2);
        graph.addEdge("C", "D", 3);
        graph.addEdge("A", "D", 4);
    }

    @Test
    void testCalculateInDegrees() {
        Map<String, Integer> inDegrees = BottleneckActivities.calculateInDegrees(graph);

        assertEquals(0, inDegrees.get("A")); // "A" has no incoming edges
        assertEquals(1, inDegrees.get("B")); // "B" has 1 incoming edge
        assertEquals(1, inDegrees.get("C")); // "C" has 1 incoming edge
        assertEquals(2, inDegrees.get("D")); // "D" has 2 incoming edges
    }

    @Test
    void testCalculateOutDegrees() {
        Map<String, Integer> outDegrees = BottleneckActivities.calculateOutDegrees(graph);

        assertEquals(2, outDegrees.get("A")); // "A" has 2 outgoing edges
        assertEquals(1, outDegrees.get("B")); // "B" has 1 outgoing edge
        assertEquals(1, outDegrees.get("C")); // "C" has 1 outgoing edge
        assertEquals(0, outDegrees.get("D")); // "D" has no outgoing edges
    }

    @Test
    void testIdentifyBottlenecks() {
        List<String> bottlenecks = BottleneckActivities.identifyBottlenecks(graph);

        // Bottlenecks should be sorted by total degree (in + out)
        assertEquals("A", bottlenecks.get(0)); // "A" has the highest total degree (2 out, 0 in)
        assertEquals("D", bottlenecks.get(1)); // "D" has the next highest total degree (2 in, 0 out)
        assertEquals("B", bottlenecks.get(2)); // "B" has the next highest total degree (1 in, 1 out)
        assertEquals("C", bottlenecks.get(3)); // "C" has the lowest total degree (1 in, 1 out)
    }

    @Test
    void testEmptyGraph() {
        MapGraph<String, Integer> emptyGraph = new MapGraph<>(true);

        assertTrue(BottleneckActivities.calculateInDegrees(emptyGraph).isEmpty());
        assertTrue(BottleneckActivities.calculateOutDegrees(emptyGraph).isEmpty());
        assertTrue(BottleneckActivities.identifyBottlenecks(emptyGraph).isEmpty());
    }

    @Test
    void testSingleVertexGraph() {
        MapGraph<String, Integer> singleVertexGraph = new MapGraph<>(true);
        singleVertexGraph.addVertex("A");

        assertEquals(Map.of("A", 0), BottleneckActivities.calculateInDegrees(singleVertexGraph));
        assertEquals(Map.of("A", 0), BottleneckActivities.calculateOutDegrees(singleVertexGraph));
        assertEquals(List.of("A"), BottleneckActivities.identifyBottlenecks(singleVertexGraph));
    }
}
