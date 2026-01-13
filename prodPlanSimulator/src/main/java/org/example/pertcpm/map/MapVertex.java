package org.example.pertcpm.map;

import org.example.pertcpm.Edge;

import java.util.*;

/**
 * Represents a vertex in a graph.
 *
 * @param <V> the type of the vertex
 * @param <E> the type of the edge
 */
public class MapVertex<V, E> {

    private final V element;                      // Vertex information
    private final Map<V, Edge<V, E>> outVerts;    // Adjacent vertices

    /**
     * Constructs a new MapVertex with the given element.
     *
     * @param vert the vertex element
     * @throws IllegalArgumentException if the vertex element is null
     */
    public MapVertex(V vert) {
        if (vert == null) throw new IllegalArgumentException("Vertex information cannot be null!");
        this.element = vert;
        this.outVerts = new LinkedHashMap<>();
    }

    /**
     * Returns the element of this vertex.
     *
     * @return the element of this vertex
     */
    public V getElement() {
        return element;
    }

    /**
     * Adds an adjacent vertex with the given edge.
     *
     * @param vAdj the adjacent vertex
     * @param edge the edge connecting to the adjacent vertex
     */
    public void addAdjVert(V vAdj, Edge<V, E> edge) {
        outVerts.put(vAdj, edge);
    }

    /**
     * Removes the adjacent vertex.
     *
     * @param vAdj the adjacent vertex to remove
     */
    public void remAdjVert(V vAdj) {
        outVerts.remove(vAdj);
    }

    /**
     * Returns the edge connecting to the given adjacent vertex.
     *
     * @param vAdj the adjacent vertex
     * @return the edge connecting to the adjacent vertex, or null if no such edge exists
     */
    public Edge<V, E> getEdge(V vAdj) {
        return outVerts.get(vAdj);
    }

    /**
     * Returns the number of adjacent vertices.
     *
     * @return the number of adjacent vertices
     */
    public int numAdjVerts() {
        return outVerts.size();
    }

    /**
     * Returns a collection of all adjacent vertices.
     *
     * @return a collection of all adjacent vertices
     */
    public Collection<V> getAllAdjVerts() {
        return new ArrayList<>(outVerts.keySet());
    }

    /**
     * Returns a collection of all outgoing edges.
     *
     * @return a collection of all outgoing edges
     */
    public Collection<Edge<V, E>> getAllOutEdges() {
        return new ArrayList<>(outVerts.values());
    }

    @Override
    public String toString() {
        StringBuilder st = new StringBuilder(element + ": \n");
        if (!outVerts.isEmpty()) {
            for (V vert : outVerts.keySet()) {
                Edge<V, E> edge = outVerts.get(vert);
                st.append("   ").append(edge.getVOrig()).append(" -> ").append(edge.getVDest()).append("\n");
                st.append("Weight: ").append(edge.getWeight()).append("\n");
            }
        }
        return st.toString();
    }
}