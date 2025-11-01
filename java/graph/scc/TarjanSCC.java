package graph.scc;

import model.Graph;
import java.util.*;

public class TarjanSCC {
    public static class Result {
        public final int[] comp;
        public final int compCount;
        public final List<List<Integer>> components;
        public Result(int[] comp, int compCount, List<List<Integer>> components) {
            this.comp = comp; this.compCount = compCount; this.components = components;
        }
    }

    private int time;
    private int[] disc, low, comp;
    private boolean[] onStack;
    private Deque<Integer> st;
    private int compCount;
    private List<List<Integer>> comps;

    public Result run(Graph g) {
        int n = g.n();
        time = 0;
        disc = new int[n];
        low = new int[n];
        comp = new int[n];
        Arrays.fill(disc, -1);
        Arrays.fill(low, -1);
        Arrays.fill(comp, -1);
        onStack = new boolean[n];
        st = new ArrayDeque<>();
        comps = new ArrayList<>();
        compCount = 0;
        for (int v = 0; v < n; v++) if (disc[v] == -1) dfs(g, v);
        return new Result(comp, compCount, comps);
    }

    private void dfs(Graph g, int u) {
        disc[u] = low[u] = time++;
        st.push(u);
        onStack[u] = true;
        for (Graph.Edge e : g.edges(u)) {
            int v = e.to;
            if (disc[v] == -1) { dfs(g, v); low[u] = Math.min(low[u], low[v]); }
            else if (onStack[v]) low[u] = Math.min(low[u], disc[v]);
        }
        if (low[u] == disc[u]) {
            List<Integer> cur = new ArrayList<>();
            while (true) {
                int v = st.pop();
                onStack[v] = false;
                comp[v] = compCount;
                cur.add(v);
                if (v == u) break;
            }
            comps.add(cur);
            compCount++;
        }
    }
}
