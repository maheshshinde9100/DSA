package graph;

import java.util.Scanner;
public class DijkstraAlgorithm{
    int[][] graph;
    int V;
    int INF = Integer.MAX_VALUE;
    DijkstraAlgorithm(int V){
        this.V = V;
    }
    void dijkstra(int[][] graph,int src){
        int[] distance = new int[V];
        boolean[] visited = new boolean[V];

        for(int i=0;i<V;i++){
            distance[i] = INF;
            visited[i] = false;
        }
        distance[src] = 0;

        for(int i=0;i<V-1;i++){
            int u = getMinIndex(distance,visited);
            visited[u] = true;
            for(int v=0;v<V;v++){
                if(!visited[v] && graph[u][v]!=0 && distance[u] + graph[u][v] < distance[v]){
                    distance[v] = distance[u] + graph[u][v];
                }
            }
        }
        printShortestPaths(distance);
    }
    int getMinIndex(int[] distance,boolean[] visited) {
        int minDist = INF;
        int minIndex = -1;
        for (int i = 0; i < V ; i++) {
            if (!visited[i] && distance[i] < minDist) {
                minDist = distance[i];
                minIndex = i;
            }
        }
        return minIndex;
    }

    void printShortestPaths(int distance[]){
        for(int i=0;i<V;i++){
            System.out.println(i+" ->\t\t"+distance[i]);
        }
    }

    public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            int graph[][] = {
                    {0, 10, 0, 30, 100},
                    {10, 0, 50, 0, 0},
                    {0, 50, 0, 20, 10},
                    {30, 0, 20, 0, 60},
                    {100, 0, 10, 60, 0}
            };
            DijkstraAlgorithm obj = new DijkstraAlgorithm(graph.length);
            obj.dijkstra(graph, 0);
        }
}