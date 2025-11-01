package graph.scc;

import model.Graph;
import java.util.*;

public class Condensation {
    public static class Built {
        public final Graph dag;
        public final int[] comp;
        public final int compCount;
        public Built(Graph dag, int[] comp, int compCount) {
            this.dag = dag; this.comp = comp; this.compCount = compCount;
        }
    }

    public static Built build(Graph g, TarjanSCC.Result scc) {
        int c = scc.compCount;
        Graph dag = new Graph(c, true);
        Set<Long> seen = new HashSet<>();
        for (int u = 0; u < g.n(); u++) {
            int cu = scc.comp[u];
            for (Graph.Edge e : g.edges(u)) {
                int cv = scc.comp[e.to];
                if (cu == cv) continue;
                long key = ((long)cu<<32) ^ (cv & 0xffffffffL);
                if (!seen.contains(key)) {
                    dag.addEdge(cu, cv, e.w);
                    seen.add(key);
                } else {
                    for (Graph.Edge ex : dag.edges(cu)) {
                        if (ex.to == cv && e.w < ex.w) {
                            dag.edges(cu).remove(ex);
                            dag.addEdge(cu, cv, e.w);
                            break;
                        }
                    }
                }
            }
        }
        return new Built(dag, scc.comp, scc.compCount);
    }
}
