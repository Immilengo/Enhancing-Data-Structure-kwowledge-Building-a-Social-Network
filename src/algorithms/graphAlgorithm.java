package src.algorithms;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class graphAlgorithm {
 
    // BFS para encontrar conexôes até 3º grau
    public static List<String> findConnectionsWithinDegrees(
        Map<String, Set<String>> graph, String startUserId, int maxDegrees
    ){
        List<String> connections = new ArrayList<>();
        Queue<String> queue = new LinkedList<>();
        Map<String, Integer> distances = new HashMap<>();

        queue.offer(startUserId);
        distances.put(startUserId, 0);

        while(!queue.isEmpty()){
            String current = queue.poll();
            int currentDistance = distances.get(current);

            if (currentDistance > 0 && currentDistance <= maxDegrees)
                connections.add(current);
            if (currentDistance < maxDegrees) {
                for(String neighbor : graph.getOrDefault(current, new HashSet<>())){
                    if (!distances.containsKey(neighbor)) {
                        distances.put(neighbor, currentDistance + 1);
                        queue.offer(neighbor);
                    }
                }
            }
        }
        return connections;
    }

    // encontrar caminho mais curto entre 2 usuários
    public static List<String> findShortestPath(
        Map<String, Set<String>> graph, String start, String end
    ){
        if (!graph.containsKey(start) || !graph.containsKey(end))
            return Collections.emptyList();
        
        Map<String, String> predecessors = new HashMap<>();
        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        queue.offer(start);
        visited.add(start);
        predecessors.put(start, null);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            if(current.equals(end))
                return reconstructPath(predecessors, end);
            for(String neigbor : graph.get(current)){
                if (!visited.contains(neigbor)) {
                    visited.add(neigbor);
                    predecessors.put(neigbor, current);
                    queue.offer(neigbor);
                }
            }
        }
        return Collections.emptyList();
    }
    private static List<String> reconstructPath(Map<String, String> prodecessors, String end){
        List<String> path = new LinkedList<>();
        String current = end;

        while(current != null){
            path.add(current);
            current = prodecessors.get(current);
        }
        return path;
    }
}
