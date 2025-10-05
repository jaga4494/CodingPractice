package Graph;

import java.util.*;

// min spanning tree O(V^2)
public class Prim {
    private int[][] graph;
    private int v, src;
    int dist[];

    Prim(int[][] graph, int v, int src) {
        this.v = v;
        this.src = src;
        this.graph = new int[v][v];

        for (int i = 0; i < v; ++i) {
            this.graph[i] = new int[v];
            for (int j = 0; j < v; ++j) {
                this.graph[i][j] = graph[i][j];
            }
        }

        this.dist = new int[v];
        for (int i = 0; i < v; ++i) {
            this.dist[i] = Integer.MAX_VALUE;
        }

    }

    public static void main(String args[]) {

        int v = 5;
        int src = 0;
        int graph[][] = new int[][] {   { 0, 2, 0, 6, 0 }, 
                                        { 2, 0, 3, 8, 5 }, 
                                        { 0, 3, 0, 0, 7 }, 
                                        { 6, 8, 0, 0, 9 },
                                        { 0, 5, 7, 9, 0 } };

        Prim prim = new Prim(graph, v, src);
        prim.MST();
    }

    private void MST() {
        Set<Integer> splSet = new HashSet<>();

        int parent[] = new int[v];
        parent[src] = -1;

        dist[src] = 0;
        
        for(int i =0; i< v-1; ++i) {
            int u = findMinNotInSplSet(dist, splSet);
            splSet.add(u);

            if(u == -1) continue;

            for(int j = 0; j< v; ++j) {
                // u!=j - same vertex
                // g[u][j] != 0 - no edge u-v exists
                if(u != j && !splSet.contains(j) && graph[u][j] != 0 && graph[u][j] < dist[j]) {
                    dist[j] = graph[u][j];
                    parent[j] = u;
                }
            }

        }

        for(int i=1 ;i<v; ++i) { // skkipping the start vertex
            System.out.println("Distance from " + parent[i] + " to " + i + " is " + dist[i]);
        }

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
