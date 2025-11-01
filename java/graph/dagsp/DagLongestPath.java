package graph.dagsp;

import model.Graph;
import java.util.*;

public class DagLongestPath {
    public static class Result {
        public final long[] dist;
        public final int[] prev;
        public Result(long[] dist, int[] prev) {
            this.dist = dist; this.prev = prev;
        }
    }

    public static Result longest(Graph dag, List<Integer> topo, int s) {
        int n = dag.n();
        long NEG = Long.MIN_VALUE / 4;
        long[] dist = new long[n];
        int[] prev = new int[n];
        Arrays.fill(dist, NEG);
        Arrays.fill(prev, -1);
        dist[s] = 0;
        for (int u : topo) {
            if (dist[u] == NEG) continue;
            for (Graph.Edge e : dag.edges(u)) {
                long nd = dist[u] + e.w;
                if (nd > dist[e.to]) {
                    dist[e.to] = nd;
                    prev[e.to] = u;
                }
            }
        }
        return new Result(dist, prev);
    }
}
