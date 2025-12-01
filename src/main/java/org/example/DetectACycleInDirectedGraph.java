package org.example;

import java.util.ArrayList;
import java.util.List;

public class DetectACycleInDirectedGraph {

    public static boolean dfs(List<List<Integer>> graph, int node, boolean visited[], boolean pathVisited[]) {
        visited[node] = true;
        pathVisited[node] = true;

        for (int neighbor : graph.get(node)) {
            if (!visited[neighbor]) {
                if (dfs(graph, neighbor, visited, pathVisited)) {
                    return true;
                }
            } else if (pathVisited[neighbor]) {
                return true;
            }
        }
        pathVisited[node] = false;
        return false;
    }


    public static boolean findCycle(int matrix[][]) {
        int n = matrix.length;
        boolean visited[] = new boolean[n];
        boolean pathVisited[] = new boolean[n];

        List<List<Integer>> adjList = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adjList.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] == 1 && i != j) {
                    adjList.get(i).add(j);
                }
            }
        }


        boolean hasCycle = false;
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                if (dfs(adjList, i, visited, pathVisited)) {
                    hasCycle = true;
                    break;
                }
            }
        }

        return hasCycle;
    }


    public static void main(String[] args) {

        int[][] matrix = {
                {0, 1, 0},
                {0, 0, 1},
                {0, 1, 0}
        };
        System.out.println(findCycle(matrix));
    }
}