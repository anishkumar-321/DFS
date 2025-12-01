package org.example;

import java.util.ArrayList;
import java.util.List;

public class ConnectedComponents {

    public static void dfs(List<List<Integer>> graph, int node, boolean[] visited) {
        visited[node] = true;

        for (int neighbor : graph.get(node)) {
            if (!visited[neighbor]) {
                dfs(graph, neighbor, visited);
            }
        }
    }

    public static int findConnectedComponents(int[][] matrix){

        int n = matrix.length;
        List<List<Integer>> adjList = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adjList.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] == 1 && i != j) {
                    adjList.get(i).add(j);
                    adjList.get(j).add(i);
                }
            }
        }

        boolean visited[] = new boolean[n];
        int numberOfProvinces=0;
        for(int index=0;index<n;index++){
            if(!visited[index]){
                numberOfProvinces++;
                dfs(adjList,index,visited);
            }
        }
        return numberOfProvinces;
    }

    public static void main(String[] args) {
        int[][] matrix = {
                {1, 1, 0},
                {1, 1, 0},
                {0, 0, 1}
        };
       findConnectedComponents(matrix);
    }

}
