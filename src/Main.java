import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Select a task to run:");
        System.out.println("1 - Task 3 (DFS/BFS)");
        System.out.println("2 - Task 5 (Dijkstra's Algorithm)");

        int userChoice = scanner.nextInt();

        if (userChoice == 1) {
            GraphService graph = new GraphService();
            graph.addEdge("A", "C"); graph.addEdge("A", "B"); graph.addEdge("A", "D");
            graph.addEdge("B", "C"); graph.addEdge("B", "E"); graph.addEdge("B", "G");
            graph.addEdge("C", "D"); graph.addEdge("E", "G"); graph.addEdge("E", "F");
            graph.addEdge("F", "G");

            System.out.println("Starting crawls for a node A:");
            graph.executeDepthFirstSearch("A");
            graph.executeBreadthFirstSearch("A");

        } else if (userChoice == 2) {
            RouteService route = new RouteService();
            route.addConnection("Edinburgh", "Stirling", 50);
            route.addConnection("Edinburgh", "Perth", 100);
            route.addConnection("Edinburgh", "Glasgow", 70);
            route.addConnection("Glasgow", "Stirling", 50);
            route.addConnection("Stirling", "Perth", 40);
            route.addConnection("Perth", "Dundee", 60);

            System.out.println("Finding the way Edinburgh -> Dundee:");
            route.calculateShortestPath("Edinburgh", "Dundee");
        } else {
            System.out.println("Wrong choice.");
        }

        scanner.close();
    }
}