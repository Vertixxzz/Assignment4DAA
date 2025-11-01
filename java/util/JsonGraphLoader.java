package util;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import model.Graph;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class JsonGraphLoader {
    public static class EdgeDTO {
        @SerializedName("u") public int u;
        @SerializedName("v") public int v;
        @SerializedName("w") public int w;
    }
    public static class GraphDTO {
        @SerializedName("directed") public boolean directed;
        @SerializedName("n") public int n;
        @SerializedName("edges") public List<EdgeDTO> edges;
        @SerializedName("source") public Integer source;
        @SerializedName("weight_model") public String weightModel;
    }
    public static class Loaded {
        public final Graph graph;
        public final int source;
        public final String weightModel;
        public Loaded(Graph g, int s, String wm) { this.graph = g; this.source = s; this.weightModel = wm; }
    }

    public static Loaded load(String path) throws IOException {
        String json = Files.readString(Path.of("src/main/java/resources/tasks.json"));
        GraphDTO dto = new Gson().fromJson(json, GraphDTO.class);
        Graph g = new Graph(dto.n, dto.directed);
        for (EdgeDTO e : dto.edges) g.addEdge(e.u, e.v, e.w);
        int s = dto.source != null ? dto.source : 0;
        String wm = dto.weightModel != null ? dto.weightModel : "edge";
        return new Loaded(g, s, wm);
    }
}
