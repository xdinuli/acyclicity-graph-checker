/**
 * DirectedGraph.java
 * Student: Dinuli Hangawaththa
 * Student ID: 20232631 | W2153575
 *
 * Represents a directed graph using an adjacency list.
 * Supports adding vertices and edges, finding and removing sinks,
 * and making deep copies for use by the algorithm.
 */

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class DirectedGraph {

    private final Map<Integer, Set<Integer>> outEdges;
    private final Set<Integer> vertices;

    // ------------------------------------------------------------------ //
    //  Construction                                                        //
    // ------------------------------------------------------------------ //

    public DirectedGraph() {
        outEdges = new HashMap<>();
        vertices = new HashSet<>();
    }

    public DirectedGraph(DirectedGraph other) {
        vertices = new HashSet<>(other.vertices);
        outEdges = new HashMap<>();
        for (Map.Entry<Integer, Set<Integer>> entry : other.outEdges.entrySet()) {
            outEdges.put(entry.getKey(), new HashSet<>(entry.getValue()));
        }
    }

    // ------------------------------------------------------------------ //
    //  Mutation                                                            //
    // ------------------------------------------------------------------ //

    public void addVertex(int v) {
        vertices.add(v);
        outEdges.putIfAbsent(v, new HashSet<>());
    }

    public void addEdge(int from, int to) {
        addVertex(from);
        addVertex(to);
        outEdges.get(from).add(to);
    }

    public void removeVertex(int v) {
        vertices.remove(v);
        outEdges.remove(v);
        // Remove v from every successor set (incoming edge removal)
        for (Set<Integer> successors : outEdges.values()) {
            successors.remove(v);
        }
    }

    // ------------------------------------------------------------------ //
    //  Queries                                                             //
    // ------------------------------------------------------------------ //

    public boolean isEmpty() {
        return vertices.isEmpty();
    }

    public int size() {
        return vertices.size();
    }

    public Set<Integer> getVertices() {
        return new HashSet<>(vertices);
    }

    public Set<Integer> getSuccessors(int v) {
        return outEdges.getOrDefault(v, new HashSet<>());
    }

    public boolean isSink(int v) {
        return outEdges.getOrDefault(v, new HashSet<>()).isEmpty();
    }

    public Integer findSink() {
        for (int v : vertices) {
            if (isSink(v)) {
                return v;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("DirectedGraph{\n");
        for (int v : vertices) {
            sb.append("  ").append(v).append(" -> ").append(outEdges.get(v)).append("\n");
        }
        sb.append("}");
        return sb.toString();
    }
}
