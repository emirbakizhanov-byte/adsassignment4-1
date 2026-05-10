import java.util.*;

public class GraphSearch {
    private Map<String, List<String>> adj = new LinkedHashMap<>();

    public void addEdge(String v, String w) {
        adj.computeIfAbsent(v, k -> new ArrayList<>()).add(w);
    }

    public void performDFS(String start) {
        Set<String> visited = new LinkedHashSet<>();
        dfsRecursive(start, visited);
        System.out.println("DFS Sequence: " + String.join(", ", visited));
    }

    private void dfsRecursive(String v, Set<String> visited) {
        visited.add(v);
        for (String neighbor : adj.getOrDefault(v, new ArrayList<>())) {
            if (!visited.contains(neighbor)) {
                dfsRecursive(neighbor, visited);
            }
        }
    }

    public void performBFS(String start) {
        Set<String> visited = new LinkedHashSet<>();
        Queue<String> queue = new LinkedList<>();

        visited.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {
            String v = queue.poll();
            for (String neighbor : adj.getOrDefault(v, new ArrayList<>())) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        System.out.println("BFS Sequence: " + String.join(", ", visited));
    }

    public static void main(String[] args) {
        GraphSearch graph = new GraphSearch();
        graph.addEdge("A", "C"); graph.addEdge("A", "B"); graph.addEdge("A", "D");
        graph.addEdge("B", "A"); graph.addEdge("B", "C"); graph.addEdge("B", "E"); graph.addEdge("B", "G");
        graph.addEdge("C", "A"); graph.addEdge("C", "B"); graph.addEdge("C", "D");
        graph.addEdge("D", "C"); graph.addEdge("D", "A");
        graph.addEdge("E", "G"); graph.addEdge("E", "F"); graph.addEdge("E", "B");
        graph.addEdge("F", "G"); graph.addEdge("F", "E");
        graph.addEdge("G", "F"); graph.addEdge("G", "B");

        graph.performDFS("A");
        graph.performBFS("A");
    }
}