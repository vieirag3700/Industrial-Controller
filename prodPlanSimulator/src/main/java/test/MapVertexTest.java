package test;

import org.example.pertcpm.Edge;
import org.example.pertcpm.map.MapVertex;
import org.junit.jupiter.api.Test;

import java.util.Collection;

import static org.junit.jupiter.api.Assertions.*;

public class MapVertexTest {

    @Test
    public void testAddAdjVert_AddSingleEdge() {
        MapVertex<String, Integer> vertex = new MapVertex<>("A");
        Edge<String, Integer> edge = new Edge<>("A", "B", 5);

        vertex.addAdjVert("B", edge);

        assertEquals(1, vertex.numAdjVerts());
        assertEquals(edge, vertex.getEdge("B"));
    }

    @Test
    public void testAddAdjVert_AddMultipleEdges() {
        MapVertex<String, Integer> vertex = new MapVertex<>("A");
        vertex.addAdjVert("B", new Edge<>("A", "B", 5));
        vertex.addAdjVert("C", new Edge<>("A", "C", 10));

        assertEquals(2, vertex.numAdjVerts());
    }

    @Test
    public void testRemoveAdjVert() {
        MapVertex<String, Integer> vertex = new MapVertex<>("A");
        vertex.addAdjVert("B", new Edge<>("A", "B", 5));
        vertex.remAdjVert("B");

        assertEquals(0, vertex.numAdjVerts());
        assertNull(vertex.getEdge("B"));
    }

    @Test
    public void testGetAllAdjVerts() {
        MapVertex<String, Integer> vertex = new MapVertex<>("A");
        vertex.addAdjVert("B", new Edge<>("A", "B", 5));
        vertex.addAdjVert("C", new Edge<>("A", "C", 10));

        Collection<String> adjVerts = vertex.getAllAdjVerts();
        assertTrue(adjVerts.contains("B"));
        assertTrue(adjVerts.contains("C"));
    }

    @Test
    public void testGetAllOutEdges() {
        MapVertex<String, Integer> vertex = new MapVertex<>("A");
        Edge<String, Integer> edge1 = new Edge<>("A", "B", 5);
        Edge<String, Integer> edge2 = new Edge<>("A", "C", 10);

        vertex.addAdjVert("B", edge1);
        vertex.addAdjVert("C", edge2);

        Collection<Edge<String, Integer>> edges = vertex.getAllOutEdges();
        assertTrue(edges.contains(edge1));
        assertTrue(edges.contains(edge2));
    }

    @Test
    public void testToString() {
        MapVertex<String, Integer> vertex = new MapVertex<>("A");
        vertex.addAdjVert("B", new Edge<>("A", "B", 5));
        String expected = "A: \n   A -> B\nWeight: 5\n";
        assertEquals(expected, vertex.toString());
    }
}
