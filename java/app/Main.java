package app;

import graph.dagsp.DagLongestPath;
import graph.dagsp.DagShortestPaths;
import graph.scc.Condensation;
import graph.scc.TarjanSCC;
import graph.topo.TopologicalSort;
import model.Graph;
import util.JsonGraphLoader;

import java.nio.file.Paths;
import java.util.*;

public class Main {
    static List<Integer> reconstruct(int t, int[] prev) {
        List<Integer> path = new ArrayList<>();
        if (t < 0) return path;
        while (t != -1) { path.add(t); t = prev[t]; }
        Collections.reverse(path);
        return path;
    }

    static List<Integer> deriveOriginalOrder(int compCount, int[] comp, List<List<Integer>> components, List<Integer> topo) {
        List<Integer> order = new ArrayList<>();
        Map<Integer, List<Integer>> map = new HashMap<>();
        for (int cid = 0; cid < components.size(); cid++) map.put(cid, components.get(cid));
        for (int c : topo) {
            List<Integer> vs = map.getOrDefault(c, List.of());
            order.addAll(vs);
        }
        return order;
    }

    public static void main(String[] args) throws Exception {
        String path = args.length > 0 ? args[0] : Paths.get("tasks.json").toString();
        JsonGraphLoader.Loaded loaded = JsonGraphLoader.load(path);
        Graph g = loaded.graph;
        int source = loaded.source;

        TarjanSCC sccAlgo = new TarjanSCC();
        TarjanSCC.Result scc = sccAlgo.run(g);

        Condensation.Built built = Condensation.build(g, scc);
        Graph dag = built.dag;

        List<Integer> topo = TopologicalSort.kahn(dag);

        int sourceComp = scc.comp[source];

        DagShortestPaths.Result sp = DagShortestPaths.shortest(dag, topo, sourceComp);
        DagLongestPath.Result lp = DagLongestPath.longest(dag, topo, sourceComp);

        long bestLen = Long.MIN_VALUE;
        int bestNode = -1;
        for (int i = 0; i < dag.n(); i++) {
            if (lp.dist[i] > bestLen) { bestLen = lp.dist[i]; bestNode = i; }
        }

        System.out.println("SCC count: " + scc.compCount);
        for (int i = 0; i < scc.components.size(); i++) {
            List<Integer> compNodes = scc.components.get(i);
            System.out.println("SCC " + i + " size=" + compNodes.size() + " nodes=" + compNodes);
        }

        System.out.println("Condensation DAG nodes: " + dag.n());
        System.out.println("Topological order (components): " + topo);

        List<Integer> originalOrder = deriveOriginalOrder(scc.compCount, scc.comp, scc.components, topo);
        System.out.println("Derived order (original tasks): " + originalOrder);

        System.out.println("Shortest distances from component " + sourceComp + ": " + Arrays.toString(sp.dist));

        List<Integer> critPath = reconstruct(bestNode, lp.prev);
        System.out.println("Critical path (components): " + critPath + " length=" + bestLen);
    }
}
