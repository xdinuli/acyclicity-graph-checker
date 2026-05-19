/**
 * Main.java
 * Student: Dinuli Hangawaththa
 * Student ID: 20232631 | W2153575
 * Entry point for the acyclicity checker.
 * Reads a graph from a file given as a command-line argument,
 * checks if it is acyclic, and prints the result.
 * Usage: java Main <input-file>
 */

import java.io.IOException;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        if (args.length < 1) {
            System.err.println("Usage: java Main <input-file>");
            System.exit(1);
        }

        String filename = args[0];
        DirectedGraph graph;

        // ---- Task 3: Parse input file ----
        try {
            graph = GraphParser.parse(filename);
        } catch (IOException e) {
            System.err.println("[Error] Could not read file \"" + filename + "\": " + e.getMessage());
            System.exit(1);
            return; // keeps the compiler happy
        } catch (IllegalArgumentException e) {
            System.err.println("[Error] Malformed input: " + e.getMessage());
            System.exit(1);
            return;
        }
        System.out.println("\nLoaded graph:");
        System.out.println(graph);

        // ---- Task 4: Check acyclicity ----
        boolean acyclic = AcyclicityChecker.isAcyclic(graph);

        System.out.println("\n=== Result ===");
        if (acyclic) {
            System.out.println("The graph IS acyclic → answer: YES");
        } else {
            System.out.println("The graph is NOT acyclic → answer: NO");

            // ---- Task 5: Find and print a cycle ----
            List<Integer> cycle = AcyclicityChecker.findCycle(graph);
            if (cycle != null) {
                System.out.print("Cycle found: ");
                for (int i = 0; i < cycle.size(); i++) {
                    System.out.print(cycle.get(i));
                    if (i < cycle.size() - 1) {
                        System.out.print(" -> ");
                    }
                }
                System.out.println();
            } else {
                // Should not happen if isAcyclic returned false
                System.out.println("[Warning] Could not reconstruct a cycle.");
            }
        }
    }
}