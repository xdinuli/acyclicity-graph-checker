## Overview

A Java program that checks whether a given directed graph is **acyclic** (contains no cycles).  
It uses the **sink elimination algorithm** and outputs every step of the process so the result can be independently verified. If a cycle exists, the program finds and prints it.

---

## How to Compile and Run

**Compile**
```bash
mkdir out
javac -d out src/*.java
```

**Run**
```bash
java -cp out Main <path-to-input-file>
```

**Examples**
```bash
java -cp out Main inputs/a_40_0.txt
java -cp out Main inputs/c_40_0.txt
java -cp out Main benchmarks/acyclic/a_1280_0.txt
java -cp out Main benchmarks/cyclic/c_5120_2.txt
```

---

## Input File Format

Each file should contain one directed edge per line as two integers:

```
<from> <to>
```

An optional first line with a single integer is treated as the total vertex count.  
Lines starting with `#` are ignored (comments).

**Example:**
```
6
0 1
0 2
1 3
2 3
3 4
4 5
```

---

## Example Output

**Acyclic graph:**
```
[Parser] Read 82 line(s) from "inputs/a_40_0.txt".
[Parser] Graph has 40 vertex/vertices.

=== Sink Elimination Algorithm ===
Step 1: Sink found = 24 | Remaining before removal: [0, 1, 2, ...]
         After removal: [0, 1, 2, ...]
Step 2: Sink found = 19 | ...
...
Step 41: Graph is empty → result: YES (acyclic)

=== Result ===
The graph IS acyclic → answer: YES
```

**Cyclic graph:**
```
[Parser] Read 77 line(s) from "inputs/c_40_0.txt".
[Parser] Graph has 40 vertex/vertices.

=== Sink Elimination Algorithm ===
Step 1: Sink found = 27 | ...
...
Step 11: No sink found in [0, 2, 3, ...] → result: NO (cycle exists)

=== Result ===
The graph is NOT acyclic → answer: NO
Cycle found: 0 -> 6 -> 29 -> 4 -> 13 -> 26 -> 17 -> 10 -> 9 -> 18 -> 21 -> 0
```

---

## Algorithm

### Sink Elimination (Task 4)
1. If the graph is empty → return **YES**
2. If no sink exists (vertex with no outgoing edges) → return **NO**
3. Remove any sink and repeat

A deep copy of the graph is made before running so the original is never modified.

### Cycle Finder (Task 5)
Uses recursive DFS with **WHITE / GREY / BLACK** vertex colouring.  
A back-edge to a GREY (currently active) vertex witnesses a cycle.  
The parent map is then walked back to reconstruct the exact cycle path.

---

## Data Structure

The graph is represented as an **adjacency list** using:
- `HashMap<Integer, HashSet<Integer>>` — maps each vertex to its outgoing neighbours
- `HashSet<Integer>` — tracks all vertices currently in the graph

| Operation | Complexity |
|---|---|
| Add vertex / edge | O(1) average |
| Check if sink | O(1) average |
| Find a sink | O(V) |
| Remove a vertex | O(V) |
| Deep copy | O(V + E) |

Overall time complexity: **O(V²)** for sparse graphs (E ≈ 2V).

---

## Performance Results

Benchmarks were run across graph sizes from V = 40 to V = 10,240 (doubling each step, 5 runs averaged per size).

| V | Acyclic avg (ms) | Ratio | Cyclic avg (ms) | Ratio |
|---|---|---|---|---|
| 40 | 0.094 | — | 0.047 | — |
| 80 | 0.334 | 3.56× | 0.140 | 2.97× |
| 160 | 1.235 | 3.70× | 0.424 | 3.02× |
| 320 | 4.792 | 3.88× | 2.702 | 6.37× |
| 640 | 21.687 | 4.53× | 14.438 | 5.34× |
| 1,280 | 83.191 | 3.84× | 55.176 | 3.82× |
| 2,560 | 324.3 | 3.90× | 210.2 | 3.81× |
| 5,120 | 1,313.7 | 4.05× | 1,134.9 | 5.40× |
| 10,240 | 5,565.4 | 4.24× | 4,413.3 | 3.89× |

Doubling ratios converge to ~4×, confirming **O(V²)** complexity.

---

## Requirements

- Java 11 or higher
- No external libraries required
