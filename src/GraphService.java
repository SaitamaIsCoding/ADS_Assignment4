import java.util.*;

public class GraphService {
    private Map<String, List<String>> adjacencyMap = new HashMap<>();

    public void addEdge(String source, String destination) {
        adjacencyMap.putIfAbsent(source, new ArrayList<>());
        adjacencyMap.putIfAbsent(destination, new ArrayList<>());
        adjacencyMap.get(source).add(destination);
        adjacencyMap.get(destination).add(source);
    }

    public void executeDepthFirstSearch(String startNode) {
        Set<String> visitedNodes = new LinkedHashSet<>();
        System.out.print("DFS order: ");
        dfsRecursive(startNode, visitedNodes);
        System.out.println();
    }

    private void dfsRecursive(String currentNode, Set<String> visitedNodes) {
        visitedNodes.add(currentNode);
        System.out.print(currentNode + " ");

        List<String> neighbors = adjacencyMap.getOrDefault(currentNode, new ArrayList<>());
        for (String neighbor : neighbors) {
            if (!visitedNodes.contains(neighbor)) {
                dfsRecursive(neighbor, visitedNodes);
            }
        }
    }

    public void executeBreadthFirstSearch(String startNode) {
        Set<String> visitedNodes = new LinkedHashSet<>();
        Queue<String> nodesQueue = new LinkedList<>();

        nodesQueue.add(startNode);
        visitedNodes.add(startNode);

        System.out.print("BFS order: ");
        while (!nodesQueue.isEmpty()) {
            String currentNode = nodesQueue.poll();
            System.out.print(currentNode + " ");

            List<String> neighbors = adjacencyMap.getOrDefault(currentNode, new ArrayList<>());
            for (String neighbor : neighbors) {
                if (!visitedNodes.contains(neighbor)) {
                    visitedNodes.add(neighbor);
                    nodesQueue.add(neighbor);
                }
            }
        }
        System.out.println();
    }
}