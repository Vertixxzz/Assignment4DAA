package graph.topo;

import model.Graph;
import java.util.*;

public class TopologicalSort {
    public static List<Integer> kahn(Graph dag) {
        int n = dag.n();
        int[] in = dag.indegrees();
        Deque<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) if (in[i] == 0) q.add(i);
        List<Integer> order = new ArrayList<>(n);
        while (!q.isEmpty()) {
            int u = q.removeFirst();
            order.add(u);
            for (Graph.Edge e : dag.edges(u)) {
                if (--in[e.to] == 0) q.addLast(e.to);
            }
        }
        if (order.size() != n) throw new IllegalStateException("Graph is not a DAG");
        return order;
    }
}
