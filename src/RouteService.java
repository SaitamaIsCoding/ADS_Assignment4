import java.util.*;

public class RouteService {
    private Map<String, Map<String, Integer>> roadNetwork = new HashMap<>();

    public void addConnection(String cityOne, String cityTwo, int distance) {
        roadNetwork.putIfAbsent(cityOne, new HashMap<>());
        roadNetwork.putIfAbsent(cityTwo, new HashMap<>());
        roadNetwork.get(cityOne).put(cityTwo, distance);
        roadNetwork.get(cityTwo).put(cityOne, distance);
    }

    public void calculateShortestPath(String startCity, String destinationCity) {
        Map<String, Integer> distances = new HashMap<>();
        Map<String, String> parentNodes = new HashMap<>();
        PriorityQueue<String> priorityQueue = new PriorityQueue<>(Comparator.comparingInt(distances::get));

        for (String city : roadNetwork.keySet()) {
            distances.put(city, city.equals(startCity) ? 0 : Integer.MAX_VALUE);
            priorityQueue.add(city);
        }

        while (!priorityQueue.isEmpty()) {
            String currentCity = priorityQueue.poll();
            if (currentCity.equals(destinationCity)) break;

            Map<String, Integer> neighbors = roadNetwork.get(currentCity);
            for (Map.Entry<String, Integer> neighborEntry : neighbors.entrySet()) {
                String neighborName = neighborEntry.getKey();
                int weight = neighborEntry.getValue();

                int calculatedDistance = distances.get(currentCity) + weight;
                if (calculatedDistance < distances.get(neighborName)) {
                    distances.put(neighborName, calculatedDistance);
                    parentNodes.put(neighborName, currentCity);

                    priorityQueue.remove(neighborName);
                    priorityQueue.add(neighborName);
                }
            }
        }

        printFinalResult(destinationCity, distances, parentNodes);
    }

    private void printFinalResult(String target, Map<String, Integer> distances, Map<String, String> parents) {
        System.out.println("The shortest distance: " + distances.get(target));

        List<String> fullPath = new ArrayList<>();
        for (String at = target; at != null; at = parents.get(at)) {
            fullPath.add(at);
        }
        Collections.reverse(fullPath);
        System.out.println("Path: " + String.join(" -> ", fullPath));
    }
}