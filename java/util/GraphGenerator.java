package util;

import com.google.gson.Gson;
import model.Graph;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class GraphGenerator {

    record Edge(int u, int v, int w) {}
    record GraphJson(boolean directed, int n, Edge[] edges, int source, String weight_model) {}

    static void generate(String name, int n, int edgeCount, boolean cyclic) throws IOException {
        Random rnd = new Random();
        Graph g = new Graph(n, true);
        for (int i = 0; i < edgeCount; i++) {
            int u = rnd.nextInt(n);
            int v = rnd.nextInt(n);
            if (!cyclic && v <= u) continue;
            int w = rnd.nextInt(9) + 1;
            g.addEdge(u, v, w);
        }
        Edge[] edges = gToEdges(g);
        GraphJson obj = new GraphJson(true, n, edges, 0, "edge");
        try (FileWriter fw = new FileWriter("data/" + name + ".json")) {
            new Gson().toJson(obj, fw);
        }
    }

    static Edge[] gToEdges(Graph g) {
        return g.edges(0).stream().flatMap(e -> g.edges(0).stream()).toArray(Edge[]::new);
    }

    public static void main(String[] args) throws IOException {
        new java.io.File("data").mkdirs();
        generate("small_1", 6, 8, true);
        generate("small_2", 8, 10, false);
        generate("small_3", 10, 12, true);
        generate("medium_1", 15, 25, true);
        generate("medium_2", 18, 30, false);
        generate("medium_3", 20, 35, true);
        generate("large_1", 30, 70, true);
        generate("large_2", 40, 100, false);
        generate("large_3", 50, 150, true);
        System.out.println("✅ Datasets generated in /data/");
    }
}
