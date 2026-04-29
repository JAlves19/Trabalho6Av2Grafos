import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class TreeIsomorphism {
    private final Graph graph;

    public TreeIsomorphism(Graph graph) {
        if (graph == null) {
            throw new IllegalArgumentException("graph nao pode ser nulo");
        }
        this.graph = graph;
    }

    public Graph getGraph() {
        return graph;
    }

    public boolean isTree() {
        int V = graph.V();
        int E = graph.E();

        // condição básica
        if (E != V - 1) return false;

        // checar conectividade (DFS)
        boolean[] visited = new boolean[V];
        dfs(0, visited);

        for (boolean v : visited) {
            if (!v) return false;
        }

        return true;
    }

    private void dfs(int v, boolean[] visited) {
        visited[v] = true;
        for (int w : graph.adj(v)) {
            if (!visited[w]) {
                dfs(w, visited);
            }
        }
    }

    public String getValidationMessage() {
        if (isTree()) {
            return "Entrada representa uma arvore valida.";
        } else {
            return "Entrada NAO representa uma arvore (nao conexo ou numero de arestas invalido).";
        }
    }

    public int[] getCenters() {
        int n = graph.V();

        int[] degree = new int[n];
        Queue<Integer> leaves = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int v : graph.adj(i)) {
                count++;
            }
            degree[i] = count;

            if (degree[i] <= 1) {
                leaves.add(i);
            }
        }

        int processed = leaves.size();

        while (processed < n) {
            Queue<Integer> newLeaves = new LinkedList<>();

            while (!leaves.isEmpty()) {
                int leaf = leaves.poll();

                for (int neighbor : graph.adj(leaf)) {
                    degree[neighbor]--;

                    if (degree[neighbor] == 1) {
                        newLeaves.add(neighbor);
                    }
                }
            }

            processed += newLeaves.size();
            leaves = newLeaves;
        }

        int[] centers = new int[leaves.size()];
        int i = 0;
        for (int c : leaves) {
            centers[i++] = c;
        }

        return centers;
    }

    public String getCanonicalEncoding() {
        if (!isTree()) {
            throw new IllegalStateException("Grafo nao e uma arvore");
        }

        int[] centers = getCenters();

        if (centers.length == 1) {
            return encode(centers[0], -1);
        } else {
            int c1 = centers[0];
            int c2 = centers[1];

            String code1 = encode(c1, c2);
            String code2 = encode(c2, c1);

            if (code1.compareTo(code2) < 0) {
                return "(" + code1 + code2 + ")";
            } else {
                return "(" + code2 + code1 + ")";
            }
        }
    }

    private String encode(int root, int parent) {
        List<String> childrenCodes = new ArrayList<>();

        for (int neighbor : graph.adj(root)) {
            if (neighbor != parent) {
                childrenCodes.add(encode(neighbor, root));
            }
        }

        Collections.sort(childrenCodes);

        StringBuilder sb = new StringBuilder();
        for (String code : childrenCodes) {
            sb.append(code);
        }

        return "(" + sb.toString() + ")";
    }
}
