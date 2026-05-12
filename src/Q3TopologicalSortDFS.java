import java.util.*;

public class Q3TopologicalSortDFS {

    private Map<String, List<String>> graph = new LinkedHashMap<>();
    private Set<String> visited = new HashSet<>();
    private Stack<String> stack = new Stack<>();

    public void addVertex(String v) {
        graph.putIfAbsent(v, new ArrayList<>());
    }

    public void addEdge(String from, String to) {
        graph.get(from).add(to);
    }

    public void dfs(String vertex) {
        visited.add(vertex);

        for (String neighbor : graph.get(vertex)) {
            if (!visited.contains(neighbor)) {
                dfs(neighbor);
            }
        }

        stack.push(vertex);
    }

    public void topologicalSort() {
        for (String vertex : graph.keySet()) {
            if (!visited.contains(vertex)) {
                dfs(vertex);
            }
        }

        System.out.println("Topological Sort:");
        while (!stack.isEmpty()) {
            System.out.print(stack.pop() + " ");
        }
    }

    public static void main(String[] args) {
        Q3TopologicalSortDFS g = new Q3TopologicalSortDFS();

        String[] vertices = {"m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z"};

        for (String v : vertices) {
            g.addVertex(v);
        }

        g.addEdge("m", "q");
        g.addEdge("m", "r");
        g.addEdge("m", "x");

        g.addEdge("n", "o");
        g.addEdge("n", "q");
        g.addEdge("n", "u");

        g.addEdge("o", "r");
        g.addEdge("o", "s");
        g.addEdge("o", "v");

        g.addEdge("p", "o");
        g.addEdge("p", "s");
        g.addEdge("p", "z");

        g.addEdge("q", "t");

        g.addEdge("r", "u");
        g.addEdge("r", "y");

        g.addEdge("s", "r");

        g.addEdge("u", "t");

        g.addEdge("v", "w");
        g.addEdge("v", "x");

        g.addEdge("w", "z");

        g.addEdge("y", "v");

        g.topologicalSort();
    }
}