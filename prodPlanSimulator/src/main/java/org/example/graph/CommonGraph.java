package org.example.graph;

import org.example.pertcpm.Edge;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;
import java.util.function.Predicate;

/**
 * Abstract class representing a common graph structure.
 *
 * @param <V> the type of vertices
 * @param <E> the type of edges
 */
public abstract class CommonGraph<V, E> implements Graph<V, E> {
    protected int numVerts;
    protected int numEdges;
    protected final boolean isDirected;
    protected ArrayList<V> vertices;
    /**
     * Constructs a new graph.
     *
     * @param directed whether the graph is directed
     */
    public CommonGraph(boolean directed) {
        numVerts = 0;
        numEdges = 0;
        isDirected = directed;
        vertices = new ArrayList<>();
    }

    @Override
    public boolean isDirected() {
        return isDirected;
    }

    @Override
    public int numVertices() {
        return numVerts;
    }

    @Override
    public ArrayList<V> vertices() {
        return new ArrayList<>(vertices);
    }

    @Override
    public boolean validVertex(V vert) {
        return vertices.contains(vert);
    }

    @Override
    public int key(V vert) {
        return vertices.indexOf(vert);
    }

    @Override
    public V vertex(int key) {
        if (key < 0 || key >= numVerts) return null;
        return vertices.get(key);
    }

    @Override
    public V vertex(Predicate<V> p) {
        for (V v : vertices) {
            if (p.test(v)) return v;
        }
        return null;
    }

    @Override
    public int numEdges() {
        return numEdges;
    }

    /**
     * Copies the graph from one instance to another.
     *
     * @param from the source graph
     * @param to   the target graph
     */
    protected void copy(Graph<V, E> from, Graph<V, E> to) {
        for (V v : from.vertices()) {
            to.addVertex(v);
        }

        for (Edge<V, E> e : from.edges()) {
            to.addEdge(e.getVOrig(), e.getVDest(), e.getWeight());
        }
    }

    /**
     * Compares this graph to another object for equality.
     *
     * @param otherObj the other object to compare to
     * @return true if both objects represent the same graph, false otherwise
     */
    @Override
    public boolean equals(Object otherObj) {
        if (this == otherObj) return true;
        if (!(otherObj instanceof Graph<?, ?>)) return false;

        @SuppressWarnings("unchecked")
        Graph<V, E> otherGraph = (Graph<V, E>) otherObj;

        if (numVerts != otherGraph.numVertices() || numEdges != otherGraph.numEdges() || isDirected() != otherGraph.isDirected())
            return false;

        Collection<V> tvc = new ArrayList<>(this.vertices());
        tvc.removeAll(otherGraph.vertices());
        if (!tvc.isEmpty()) return false;

        Collection<Edge<V, E>> tec = new ArrayList<>(this.edges());
        tec.removeAll(otherGraph.edges());
        return tec.isEmpty();
    }

    @Override
    public int hashCode() {
        return Objects.hash(numVerts, numEdges, isDirected, vertices);
    }

    @Override
    public abstract Graph<V, E> clone();
}