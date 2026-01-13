package org.example.pertcpm;

import org.example.graph.Graph;

import java.util.*;
public class DetectDependencies {

    /**
     * Detects if there are any circular dependencies in the given graph.
     *
     * @param graph the graph to check for circular dependencies
     * @param <V> the type of vertices in the graph
     * @param <E> the type of edges in the graph
     * @return true if a circular dependency is detected, false otherwise
     */
    public static <V, E> boolean detectCircularDependencies(Graph<V, E> graph) {
        Set<V> visited = new HashSet<>();
        Set<V> recStack = new HashSet<>();

        for (V vertex : graph.vertices()) {
            if (detectCycle(vertex, graph, visited, recStack)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Helper method to detect a cycle starting from the given vertex.
     *
     * @param current the current vertex
     * @param graph the graph
     * @param visited the set of visited vertices
     * @param recStack the recursion stack to track the current path
     * @param <V> the type of vertices in the graph
     * @param <E> the type of edges in the graph
     * @return true if a cycle is detected, false otherwise
     */
    private static <V, E> boolean detectCycle(V current, Graph<V, E> graph, Set<V> visited, Set<V> recStack) {
        if (recStack.contains(current)) {
            return true;
        }

        if (visited.contains(current)) {
            return false;
        }

        visited.add(current);
        recStack.add(current);

        for (V neighbor : graph.adjVertices(current)) {
            if (detectCycle(neighbor, graph, visited, recStack)) {
                return true;
            }
        }

        recStack.remove(current);
        return false;
    }

    /**
     * Performs a topological sort on the given graph.
     *
     * @param g the graph to sort
     * @param <V> the type of vertices in the graph
     * @param <E> the type of edges in the graph
     * @return a LinkedList containing the vertices in topologically sorted order
     */
    private static <V, E> LinkedList<V> topologicalSort(Graph<V, E> g) {
        LinkedList<V> sortedList = new LinkedList<>();
        boolean[] visited = new boolean[g.numVertices()];
        for (V vertex : g.vertices()) {
            if (!visited[g.key(vertex)]) {
                topologicalSortUtil(g, vertex, visited, sortedList);
            }
        }
        return sortedList;
    }

    /**
     * Utility method to assist with the topological sort.
     *
     * @param g the graph
     * @param vertex the current vertex
     * @param visited the array of visited vertices
     * @param sortedList the list to store the sorted vertices
     * @param <V> the type of vertices in the graph
     * @param <E> the type of edges in the graph
     */
    private static <V, E> void topologicalSortUtil(Graph<V, E> g, V vertex, boolean[] visited,
                                                   LinkedList<V> sortedList) {
        visited[g.key(vertex)] = true;
        for (V adj : g.adjVertices(vertex)) {
            if (!visited[g.key(adj)]) {
                topologicalSortUtil(g, adj, visited, sortedList);
            }
        }
        sortedList.addFirst(vertex);
    }
}