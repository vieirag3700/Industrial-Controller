package org.example;

import org.example.graph.Graph;
import org.example.pertcpm.Activity;
import org.example.pertcpm.GraphController;

import java.util.*;
/**
 * A utility class for performing topological sorting of a directed graph.
 * The topological sort is used to order the vertices in such a way that for every directed edge u -> v,
 * vertex u comes before vertex v in the ordering.
 */
public class TopologicalSort {
    /**
     * Sorts the vertices of the given graph in topological order using Kahn's algorithm.
     *
     * <p>The algorithm first calculates the in-degree of each vertex and adds all vertices with in-degree of 0 to a queue.
     * Then it processes the vertices, reducing the in-degree of their neighbors, and adding any with in-degree 0 to the queue.
     * This continues until the queue is empty. If any vertices are left unprocessed, the graph contains a cycle.</p>
     *
     * @param graph the directed acyclic graph to be sorted
     * @param <V> the type of the vertices in the graph
     * @return a list of vertices sorted in topological order
     * @throws IllegalStateException if the graph contains a cycle and cannot be topologically sorted
     */
    public static <V> List<V> sort(Graph<V, Void> graph) throws IllegalStateException {
        Map<V, Integer> inDegree = new HashMap<>();
        Queue<V> queue = new LinkedList<>();
        List<V> sortedList = new ArrayList<>();

        // Initialize in-degree for all vertices
        for (V vertex : graph.vertices()) {
            inDegree.put(vertex, 0);
        }
        for (V vertex : graph.vertices()) {
            for (V adj : graph.adjVertices(vertex)) {
                inDegree.put(adj, inDegree.get(adj) + 1);
            }
        }

        // Add vertices with in-degree 0 to the queue
        for (Map.Entry<V, Integer> entry : inDegree.entrySet()) {
            if (entry.getValue() == 0) {
                queue.add(entry.getKey());
            }
        }

        // Process vertices in topological order
        while (!queue.isEmpty()) {
            V current = queue.poll();
            sortedList.add(current);

            for (V adj : graph.adjVertices(current)) {
                inDegree.put(adj, inDegree.get(adj) - 1);
                if (inDegree.get(adj) == 0) {
                    queue.add(adj);
                }
            }
        }

        // Check if there's a cycle
        if (sortedList.size() != graph.vertices().size()) {
            throw new IllegalStateException("The graph contains a cycle and cannot be topologically sorted.");
        }

        return sortedList;
    }


}
