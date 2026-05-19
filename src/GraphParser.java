/**
 * GraphParser.java
 * Student: Dinuli Hangawaththa
 * Student ID: 20232631 | W2153575
 *
 * Reads a directed graph from a text file.
 * Each line should contain two integers representing a directed edge.
 * An optional first line with a single integer is treated as the vertex count.
 */

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class GraphParser {

    private GraphParser() {
        // Utility class – no instances needed.
    }

    public static DirectedGraph parse(String filename) throws IOException {
        DirectedGraph graph = new DirectedGraph();
        int lineNumber = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            boolean firstDataLine = true;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                line = line.trim();

                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }

                String[] parts = line.split("\\s+");

                if (firstDataLine && parts.length == 1) {
                    firstDataLine = false;
                    try {
                        int n = Integer.parseInt(parts[0]);
                        for (int i = 0; i < n; i++) {
                            graph.addVertex(i);
                        }
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException(
                                "Line " + lineNumber + " is not a valid vertex count: \"" + line + "\"");
                    }
                    continue;
                }
                firstDataLine = false;

                if (parts.length < 2) {
                    throw new IllegalArgumentException(
                            "Line " + lineNumber + " does not contain two integers: \"" + line + "\"");
                }

                try {
                    int from = Integer.parseInt(parts[0]);
                    int to   = Integer.parseInt(parts[1]);
                    graph.addEdge(from, to);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException(
                            "Line " + lineNumber + " contains a non-integer token: \"" + line + "\"");
                }
            }
        }

        System.out.println("[Parser] Read " + lineNumber + " line(s) from \"" + filename + "\".");
        System.out.println("[Parser] Graph has " + graph.size() + " vertex/vertices.");
        return graph;
    }
}
