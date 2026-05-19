/**
 * AcyclicityChecker.java
 * Student: Dinuli Hangawaththa
 * Student ID: 20232631 | W2153575
 *
 * Contains two algorithms:
 * 1. Sink elimination - checks whether a directed graph is acyclic.
 * 2. DFS cycle finder - finds and returns a cycle if one exists.
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AcyclicityChecker {

    private AcyclicityChecker() {
        // Utility class – no instances needed.
    }

    // ================================================================== //
    //  Task 4 – Sink Elimination                                          //
    // ================================================================== //

    public static boolean isAcyclic(DirectedGraph graph) {
        DirectedGraph working = new DirectedGraph(graph); // deep copy
        int step = 1;

        System.out.println("\n=== Sink Elimination Algorithm ===");
        System.out.println("Initial vertices: " + working.getVertices());
        System.out.println();

        while (true) {

            // Step 1 – graph is empty
            if (working.isEmpty()) {
                System.out.println("Step " + step + ": Graph is empty → result: YES (acyclic)");
                return true;
            }

            // Step 2 – look for a sink
            Integer sink = working.findSink();
            if (sink == null) {
                System.out.println("Step " + step + ": No sink found in " + working.getVertices()
                        + " → result: NO (cycle exists)");
                return false;
            }

            // Step 3 – remove the sink and continue
            System.out.println("Step " + step + ": Sink found = " + sink
                    + " | Remaining before removal: " + working.getVertices());
            working.removeVertex(sink);
            System.out.println("         After removal: " + working.getVertices());
            step++;
        }
    }

    // ================================================================== //
    //  Task 5 – Cycle Finder (DFS back-edge detection)                   //
    // ================================================================== //

    public static List<Integer> findCycle(DirectedGraph graph) {
        final int WHITE = 0, GREY = 1, BLACK = 2;
        Map<Integer, Integer> color  = new HashMap<>();
        Map<Integer, Integer> parent = new HashMap<>();

        for (int v : graph.getVertices()) {
            color.put(v, WHITE);
        }

        for (int start : graph.getVertices()) {
            if (color.get(start) == WHITE) {
                List<Integer> cycle = dfs(graph, start, color, parent, WHITE, GREY, BLACK);
                if (cycle != null) {
                    return cycle;
                }
            }
        }
        return null;
    }

    private static List<Integer> dfs(
            DirectedGraph graph,
            int v,
            Map<Integer, Integer> color,
            Map<Integer, Integer> parent,
            int WHITE, int GREY, int BLACK) {

        color.put(v, GREY);

        for (int w : graph.getSuccessors(v)) {
            if (color.get(w) == GREY) {
                // Back-edge v→w found: reconstruct the cycle w ⇝ v → w
                return reconstructCycle(v, w, parent);
            }
            if (color.get(w) == WHITE) {
                parent.put(w, v);
                List<Integer> cycle = dfs(graph, w, color, parent, WHITE, GREY, BLACK);
                if (cycle != null) {
                    return cycle;
                }
            }
        }

        color.put(v, BLACK);
        return null;
    }

    private static List<Integer> reconstructCycle(
            int current, int cycleStart, Map<Integer, Integer> parent) {

        List<Integer> cycle = new ArrayList<>();
        int node = current;
        while (node != cycleStart) {
            cycle.add(node);
            node = parent.get(node);
        }
        cycle.add(cycleStart);
        Collections.reverse(cycle);
        cycle.add(cycleStart);
        return cycle;
    }
}
