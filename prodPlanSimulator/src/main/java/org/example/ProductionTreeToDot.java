package org.example;

import java.io.FileWriter;
import java.io.IOException;

public class ProductionTreeToDot {
    public static void generateDotAndSvgForTree() {
        String dotContent = """
        digraph Tree {
            "finished bench" -> "varnish" [label="125ml"];
            "finished bench" -> "raw bench" [label="1"];
            "raw bench" -> "bench seat w/nut" [label="1"];
            "raw bench" -> "bench leg w/bolt" [label="4"];
            "bench seat w/nut" -> "nut M16" [label="4"];
            "bench seat w/nut" -> "bolt M6" [label="12"];
            "bench seat w/nut" -> "bench seat w/holes" [label="1"];
            "bench seat w/holes" -> "polished bench seat" [label="1"];
            "polished bench seat" -> "raw bench seat" [label="1"];
            "raw bench seat" -> "wood 3cm" [label="24cmx24cm"];
            "bench leg w/bolt" -> "threaded rod M16" [label="1"];
            "bench leg w/bolt" -> "bench leg w/hole" [label="1"];
            "bench leg w/hole" -> "polished bench leg" [label="1"];
            "polished bench leg" -> "raw bench leg" [label="1"];
            "raw bench leg" -> "wood pole 4cm" [label="28cm"];
        }
        """;

        String dotFilePath = "production_tree.dot";
        String svgFilePath = "production_tree.svg";

        // Create the DOT file
        try (FileWriter fileWriter = new FileWriter(dotFilePath)) {
            fileWriter.write(dotContent);
            System.out.println("DOT file created successfully: " + dotFilePath);
        } catch (IOException e) {
            System.err.println("Error writing DOT file: " + e.getMessage());
            return;
        }

        // Run Graphviz to convert DOT to SVG
        try {
            ProcessBuilder processBuilder = new ProcessBuilder("dot", "-Tsvg", dotFilePath, "-o", svgFilePath);
            Process process = processBuilder.start();
            int exitCode = process.waitFor();

            if (exitCode == 0) {
                System.out.println("SVG file created successfully: " + svgFilePath);
            } else {
                System.err.println("Error converting DOT to SVG. Exit code: " + exitCode);
            }
        } catch (IOException | InterruptedException e) {
            System.err.println("Error running Graphviz: " + e.getMessage());
        }
    }

}