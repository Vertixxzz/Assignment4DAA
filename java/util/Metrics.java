package util;

public class Metrics {
    public long startTime;
    public long endTime;
    public int dfsVisits;
    public int edgesRelaxed;
    public int queueOps;

    public void start() { startTime = System.nanoTime(); }
    public void stop() { endTime = System.nanoTime(); }
    public double elapsedMs() { return (endTime - startTime) / 1_000_000.0; }

    public void print(String name) {
        System.out.printf("[%s] time = %.3f ms | dfs = %d | relax = %d | qOps = %d%n",
                name, elapsedMs(), dfsVisits, edgesRelaxed, queueOps);
    }
}
