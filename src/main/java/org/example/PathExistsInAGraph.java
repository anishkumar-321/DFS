package org.example;

import java.util.ArrayList;
import java.util.List;

public class PathExistsInAGraph {

    public static boolean dfs(List<List<Integer>> graph, int node, int dest, boolean[] visited) {
        if (node == dest) return true;

        visited[node] = true;

        for (int neighbor : graph.get(node)) {
            if (!visited[neighbor]) {
                if (dfs(graph, neighbor, dest, visited)) {
                    return true;
                }
            }
        }

        return false;
    }

    public static boolean pathExists(int n, int[][] edges, int src, int dest) {
        if (n == 0) return false;
        if (src == dest) return true;

        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) graph.add(new ArrayList<>());
        for (int[] e : edges) graph.get(e[0]).add(e[1]);

        boolean[] visited = new boolean[n];
        return dfs(graph, src, dest, visited);
    }

    public static void main(String[] args) {
        int n = 5;
        int[][] edges = {{0,1},{0,2},{1,3},{3,4}};
        int src = 0;
        int dest = 4;

        System.out.println(pathExists(n, edges, src, dest));

    }

}
