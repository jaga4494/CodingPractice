package Graph;

import java.util.*;

//shortest path from source to all vertices O(v^2)
public class Dijkstra {

    private int[][] graph;
    private int v, src;
    int dist[];

    Dijkstra(int[][] graph, int v, int src) {
        this.v = v;
        this.src = src;
        this.graph = new int[v][v];
        
        for (int i=0;i<v;++i) {
            this.graph[i] = new int[v];
            for(int j=0;j< v;++j) {
                this.graph[i][j] = graph[i][j];
            }
        }

        this.dist = new int[v];
        for(int i =0; i< v; ++i) {
            this.dist[i] = Integer.MAX_VALUE;
        }

    }
    public static void main(String args[]) {
        
        int v = 9; 
        int src = 0;
        int graph[][] = new int[][] { { 0, 4, 0, 0, 0, 0, 0, 8, 0 },
                                      { 4, 0, 8, 0, 0, 0, 0, 11, 0 },
                                      { 0, 8, 0, 7, 0, 4, 0, 0, 2 },
                                      { 0, 0, 7, 0, 9, 14, 0, 0, 0 },
                                      { 0, 0, 0, 9, 0, 10, 0, 0, 0 },
                                      { 0, 0, 4, 14, 10, 0, 2, 0, 0 },
                                      { 0, 0, 0, 0, 0, 2, 0, 1, 6 },
                                      { 8, 11, 0, 0, 0, 0, 1, 0, 7 },
                                      { 0, 0, 2, 0, 0, 0, 6, 7, 0 } };

        Dijkstra d = new Dijkstra(graph, v, src);
        d.findShortestDistanceAndPathFromSourceToAll();
    }

    private void findShortestDistanceAndPathFromSourceToAll() {
        Set<Integer> splSet = new HashSet<>();

        int parent[] = new int[v];
        parent[src] = -1;

        dist[src] = 0;
        
        for(int i =0; i< v-1; ++i) {
            int u = findMinNotInSplSet(dist, splSet);
            splSet.add(u);

            if(u == -1) continue;

            for(int j = 0; j< v; ++j) {
                if(u != j && !splSet.contains(j) && graph[u][j] != 0 && 
                    dist[u] != Integer.MAX_VALUE && 
                    dist[u] + graph[u][j] < dist[j]) {
                    
                    dist[j] = dist[u] + graph[u][j];
                    parent[j] = u;
                }
            }

        }

        for(int i=0;i<v; ++i) {
            System.out.print("Distance from " + src + " to " + i + " is " + dist[i] + "\t");
            printPathFromSource(parent, i);
            System.out.println();
        }

    }

    private void printPathFromSource(int[] parent, int i) {

        if(parent[i] != -1) {
            printPathFromSource(parent, parent[i]);
        }
        System.out.print(i + " ");
    }
    private int findMinNotInSplSet(int[] dist, Set<Integer> splSet) {

        int minDist = Integer.MAX_VALUE, minIndex = -1;
        for(int i=0; i< v; ++i) {
            if(!splSet.contains(i) && dist[i] < minDist) {
                minDist = dist[i];
                minIndex = i;
            }
        }
        return minIndex;
    }    
}

