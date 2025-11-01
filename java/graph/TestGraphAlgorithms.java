package graph;

import graph.dagsp.DagLongestPath;
import graph.dagsp.DagShortestPaths;
import graph.scc.TarjanSCC;
import graph.topo.TopologicalSort;
import model.Graph;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TestGraphAlgorithms {

    @Test
    void testTarjanSimpleCycle() {
        Graph g = new Graph(3, true);
        g.addEdge(0, 1, 1);
        g.addEdge(1, 2, 1);
        g.addEdge(2, 0, 1);
        TarjanSCC scc = new TarjanSCC();
        TarjanSCC.Result r = scc.run(g);
        assertEquals(1, r.compCount);
        assertEquals(3, r.components.get(0).size());
    }

    @Test
    void testTopoSortSimpleDAG() {
        Graph g = new Graph(4, true);
        g.addEdge(0, 1, 1);
        g.addEdge(1, 2, 1);
        g.addEdge(0, 3, 1);
        List<Integer> order = TopologicalSort.kahn(g);
        assertEquals(4, order.size());
        assertTrue(order.indexOf(0) < order.indexOf(1));
        assertTrue(order.indexOf(1) < order.indexOf(2));
    }

    @Test
    void testShortestAndLongestInDAG() {
        Graph g = new Graph(4, true);
        g.addEdge(0, 1, 2);
        g.addEdge(1, 2, 3);
        g.addEdge(0, 3, 10);
        List<Integer> topo = TopologicalSort.kahn(g);
        DagShortestPaths.Result sp = DagShortestPaths.shortest(g, topo, 0);
        DagLongestPath.Result lp = DagLongestPath.longest(g, topo, 0);
        assertEquals(0, sp.dist[0]);
        assertEquals(5, sp.dist[2]);
        assertTrue(lp.dist[3] > lp.dist[2]);
    }
}
