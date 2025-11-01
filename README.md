This project implements core graph algorithms for task dependency analysis in a Smart City / Smart Campus scheduling context.
It combines Strongly Connected Components, Topological Sorting, and shortest/longest path computations in Directed Acyclic Graphs.

Project Structure

The project is organized into simple Java packages:

graph.scc – strongly connected components and condensation
graph.topo – topological sorting
graph.dagsp – shortest and longest paths in DAG
model – graph data structure
util – utilities for JSON loading, metrics, and graph generation
app – main entry point

The project uses Maven for build and dependency management.

How to Run
Place tasks.json in the project root or use one from src/main/resources.
Build the project with
mvn clean package
Run the main class with
java -cp target/graph-mvp-1.0-SNAPSHOT.jar app.Main
Optionally generate datasets with
mvn compile exec:java -Dexec.mainClass=util.GraphGenerator

Algorithms Implemented
Tarjan’s algorithm for strongly connected components
Condensation graph builder to create a DAG of SCCs
Kahn’s algorithm for topological sorting
Shortest path and critical (longest) path algorithms for DAGs
Metrics class for timing and operation counts

Data and Tests
Nine test graphs are generated in the data/ folder, including small, medium, and large examples with different densities and structures.
JUnit tests cover SCC detection, topological order correctness, and path calculations.

Metrics and Results
Each algorithm records its runtime and number of operations.
The results show that SCC detection dominates runtime on large cyclic graphs, while DAG-based computations are linear in edge count.
Critical path grows proportionally with graph depth.

Conclusion

This MVP demonstrates how fundamental graph algorithms can be combined for efficient scheduling and dependency analysis.
The modular structure makes it easy to extend with visualization or new graph metrics.
