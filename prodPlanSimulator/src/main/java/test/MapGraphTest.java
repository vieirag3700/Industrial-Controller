package test;

import org.example.pertcpm.Edge;
import org.example.pertcpm.map.MapGraph;
import org.junit.jupiter.api.Test;

import java.util.Collection;

import static org.junit.jupiter.api.Assertions.*;

public class MapGraphTest {

    @Test
    public void testAddVertex() {
        MapGraph<String, Integer> graph = new MapGraph<>(true);
        assertTrue(graph.addVertex("A"));
        assertTrue(graph.validVertex("A"));
    }

    @Test
    public void testAddDuplicateVertex() {
        MapGraph<String, Integer> graph = new MapGraph<>(true);
        graph.addVertex("A");
        assertFalse(graph.addVertex("A"));
    }

    @Test
    public void testAddEdge() {
        MapGraph<String, Integer> graph = new MapGraph<>(true);
        graph.addVertex("A");
        graph.addVertex("B");
        assertTrue(graph.addEdge("A", "B", 5));
        assertNotNull(graph.edge("A", "B"));
        assertEquals(5, graph.edge("A", "B").getWeight());
    }

    @Test
    public void testAddDuplicateEdge() {
        MapGraph<String, Integer> graph = new MapGraph<>(true);
        graph.addEdge("A", "B", 5);
        assertFalse(graph.addEdge("A", "B", 5));
    }

    @Test
    public void testEdgeNonExistentVertices() {
        MapGraph<String, Integer> graph = new MapGraph<>(true);
        assertNull(graph.edge("X", "Y"));
    }

    @Test
    public void testRemoveVertex() {
        MapGraph<String, Integer> graph = new MapGraph<>(true);
        graph.addVertex("A");
        assertTrue(graph.removeVertex("A"));
        assertFalse(graph.validVertex("A"));
    }

    @Test
    public void testRemoveNonExistentVertex() {
        MapGraph<String, Integer> graph = new MapGraph<>(true);
        assertFalse(graph.removeVertex("A"));
    }

    @Test
    public void testRemoveEdge() {
        MapGraph<String, Integer> graph = new MapGraph<>(true);
        graph.addEdge("A", "B", 5);
        assertTrue(graph.removeEdge("A", "B"));
        assertNull(graph.edge("A", "B"));
    }

    @Test
    public void testRemoveNonExistentEdge() {
        MapGraph<String, Integer> graph = new MapGraph<>(true);
        assertFalse(graph.removeEdge("A", "B"));
    }

    @Test
    public void testOutDegree() {
        MapGraph<String, Integer> graph = new MapGraph<>(true);
        graph.addEdge("A", "B", 5);
        graph.addEdge("A", "C", 5);
        assertEquals(2, graph.outDegree("A"));
    }

    @Test
    public void testInDegree() {
        MapGraph<String, Integer> graph = new MapGraph<>(true);
        graph.addEdge("A", "B", 5);
        graph.addEdge("C", "B", 5);
        assertEquals(2, graph.inDegree("B"));
    }

    @Test
    public void testOutgoingEdges() {
        MapGraph<String, Integer> graph = new MapGraph<>(true);
        graph.addEdge("A", "B", 5);
        graph.addEdge("A", "C", 10);

        Collection<Edge<String, Integer>> edges = graph.outgoingEdges("A");
        assertEquals(2, edges.size());
    }

    @Test
    public void testAdjVertices() {
        MapGraph<String, Integer> graph = new MapGraph<>(true);
        graph.addEdge("A", "B", 5);
        graph.addEdge("A", "C", 10);

        Collection<String> adjVertices = graph.adjVertices("A");
        assertTrue(adjVertices.contains("B"));
        assertTrue(adjVertices.contains("C"));
    }

    @Test
    public void testCloneGraph() {
        MapGraph<String, Integer> graph = new MapGraph<>(true);
        graph.addEdge("A", "B", 5);

        MapGraph<String, Integer> clonedGraph = graph.clone();
        assertNotNull(clonedGraph.edge("A", "B"));
        assertEquals(5, clonedGraph.edge("A", "B").getWeight());
    }

    @Test
    public void testToStringEmptyGraph() {
        MapGraph<String, Integer> graph = new MapGraph<>(true);
        assertEquals("\nGraph not defined!!", graph.toString());
    }


    @Test
    public void testAddEdgeUndirectedGraph() {
        MapGraph<String, Integer> graph = new MapGraph<>(false);
        graph.addEdge("A", "B", 5);
        assertNotNull(graph.edge("A", "B"));
        assertNotNull(graph.edge("B", "A"));
    }

    @Test
    public void testRemoveEdgeUndirectedGraph() {
        MapGraph<String, Integer> graph = new MapGraph<>(false);
        graph.addEdge("A", "B", 5);
        graph.removeEdge("A", "B");

        assertNull(graph.edge("A", "B"));
        assertNull(graph.edge("B", "A"));
    }

    @Test
    public void testSelfLoop() {
        MapGraph<String, Integer> graph = new MapGraph<>(true);
        graph.addEdge("A", "A", 5);
        assertNotNull(graph.edge("A", "A"));
    }
}
