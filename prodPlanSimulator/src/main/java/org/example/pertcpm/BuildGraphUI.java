package org.example.pertcpm;

import org.example.graph.Graph;

import java.util.ArrayList;
import java.util.List;

import java.io.*;

public class BuildGraphUI implements Runnable {

    private final GraphController controller;
    private final String activitiesFilePath;

    /**
     * Constructs a BuildGraphUI with the specified controller and activities file path.
     *
     * @param controller the GraphController to manage the graph operations
     * @param activitiesFilePath the path to the CSV file containing activity data
     */
    public BuildGraphUI(GraphController controller, String activitiesFilePath) {
        this.controller = controller;
        this.activitiesFilePath = activitiesFilePath;
    }

    /**
     * Runs the BuildGraphUI, loading the CSV file, displaying the graph in the console,
     * and exporting the graph to an image.
     */
    @Override
    public void run() {
        try {
            System.out.println("\n--- USEI17 - DISPLAY PERT/CPM GRAPH --------------------------");
            try {
                controller.loadCSVFiles(activitiesFilePath);
                System.out.println("\nFile read successfully!");
            } catch (IOException e) {
                System.err.println("Error loading CSV files: " + e.getMessage());
            }

            // Display the graph in the console
            displayGraphInConsole(controller.getGraph());

            // Generate and display the graph image
            String outputPath = System.getProperty("user.dir") + "/";
            exportGraphToImage(controller.getGraph(), outputPath);

        } catch (IOException | InterruptedException e) {
            System.err.println("Error displaying graph: " + e.getMessage());
        }
    }

    /**
     * Displays the graph in the console.
     *
     * @param graph the graph to display
     */
    private void displayGraphInConsole(Graph<Activity, Void> graph) {
        System.out.println("\nEdges:");
        for (Activity vertex : graph.vertices()) {
            for (Activity adj : graph.adjVertices(vertex)) {
                System.out.printf("From %d to %d -> Activity {ID = '%s', Description = '%s', Duration = %.1f week, Cost = %.2f , Dependencies = %s} -> Activity {ID = '%s', Description = '%s', Duration = %.1f week, Cost = %.2f , Dependencies = %s}\n",
                        graph.key(vertex), graph.key(adj),
                        vertex.getId(), vertex.getDescription(), (double) vertex.getDuration(), vertex.getTotalCost(), getDependencies(graph, vertex),
                        adj.getId(), adj.getDescription(), (double) adj.getDuration(), adj.getTotalCost(), getDependencies(graph, adj));
            }
        }
    }

    /**
     * Retrieves the dependencies of the specified activity.
     *
     * @param graph the graph containing the activities
     * @param activity the activity whose dependencies are to be retrieved
     * @return a string representation of the dependencies
     */
    public static String getDependencies(Graph<Activity, Void> graph, Activity activity) {
        List<String> dependencies = new ArrayList<>();
        for (Edge<Activity, Void> edge : graph.incomingEdges(activity)) {
            dependencies.add(edge.getVOrig().getId());
        }
        return dependencies.isEmpty() ? "Nenhuma" : dependencies.toString();
    }

    /**
     * Exports the graph to an image file.
     *
     * @param graph the graph to export
     * @param outputPath the path to save the image file
     * @throws IOException if an I/O error occurs
     * @throws InterruptedException if the process is interrupted
     */
    private void exportGraphToImage(Graph<Activity, Void> graph, String outputPath) throws IOException, InterruptedException {
        System.out.println("\nGenerating graph image...");

        // Generate the DOT content of the graph
        String dotContent = generateDOT(graph);

        // Save the DOT content to a temporary file
        File dotFile = new File(outputPath + "graph_output.dot");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(dotFile))) {
            writer.write(dotContent);
        }

        // Execute the Graphviz command to generate the image
        String imagePath = outputPath + "graph_output.png";
        Process process = Runtime.getRuntime().exec("\"C:\\Program Files\\Graphviz\\bin\\dot.exe\" -Tpng " + dotFile.getAbsolutePath() + " -o " + imagePath);
        process.waitFor();

        System.out.println("Graph image saved at: " + imagePath);

        // Open the image in the system's default viewer
        openImage(imagePath);
    }

    /**
     * Generates the DOT representation of the graph.
     *
     * @param graph the graph to represent in DOT format
     * @return the DOT representation of the graph
     */
    private String generateDOT(Graph<Activity, Void> graph) {
        StringBuilder dot = new StringBuilder("digraph G {\n");
        dot.append("rankdir=TB;\n"); // Top-to-bottom visualization
        dot.append("label=\"PERT/CPM - Gerenciamento de Projeto\";\n");
        dot.append("labelloc=\"t\";\n");
        dot.append("fontsize=20;\n");
        dot.append("fontname=\"Times,serif\";\n");
        dot.append("node [shape=ellipse, style=filled, fillcolor=white, fontname=\"Times,serif\", fontsize=14];\n");
        dot.append("edge [fontname=\"Times,serif\", fontsize=14];\n");

        for (Activity vertex : graph.vertices()) {
            String label = String.format("ID: %s\\nDescription: %s\\nDuration: %d week\\nCost: %.2f",
                    vertex.getId(), vertex.getDescription(), vertex.getDuration(), vertex.getTotalCost());
            dot.append(String.format("  \"%s\" [label=\"%s\"];\n", vertex.getId(), label));
        }

        for (Activity vertex : graph.vertices()) {
            for (Activity adj : graph.adjVertices(vertex)) {
                dot.append(String.format("  \"%s\" -> \"%s\";\n", vertex.getId(), adj.getId()));
            }
        }

        dot.append("}");
        return dot.toString();
    }

    /**
     * Opens the specified image file in the system's default viewer.
     *
     * @param imagePath the path to the image file
     * @throws IOException if an I/O error occurs
     */
    private void openImage(String imagePath) throws IOException {
        String os = System.getProperty("os.name").toLowerCase();

        if (os.contains("win")) {
            Runtime.getRuntime().exec("cmd /c start " + imagePath); // Windows
        } else if (os.contains("mac")) {
            Runtime.getRuntime().exec("open " + imagePath); // MacOS
        } else if (os.contains("nix") || os.contains("nux")) {
            Runtime.getRuntime().exec("xdg-open " + imagePath); // Linux
        } else {
            System.err.println("Cannot open image. Unsupported OS.");
        }
    }
    public void performTopologicalSort() {
        System.out.println("\n--- USEI19 - TOPOLOGICAL SORT --------------------------");
        try {
            List<Activity> sortedActivities = controller.topologicalSort();
            System.out.println("\nTopological Order of Activities:");
            for (Activity activity : sortedActivities) {
                System.out.println("ID: " + activity.getId() + ", Description: " + activity.getDescription());
            }
        } catch (IllegalStateException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}