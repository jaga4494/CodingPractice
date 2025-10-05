package Graph;
import java.util.*;

public class GraphColoring {

    public static void main(String args[]) {
        //O(V+E) for both
        // isBipartite();
        canPaintWithMcolors();
    }

    private static void canPaintWithMcolors() {
        int graph[][] = { { 0, 1, 1, 1 }, { 1, 0, 1, 0 }, { 1, 1, 0, 1 }, { 1, 0, 1, 0 } };
        int v = 4;
        int m = 3; // max colors 0,1,2

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < v; ++i) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < graph.length; ++i) {
            for (int j = 0; j < graph[0].length; ++j) {
                // > 0 because code will work in case g[i][j] represents weight.
                // usually g[i][j] = 1 means there is edge. and we check g[i][j] ==1
                if (graph[i][j] > 0)
                    adj.get(i).add(j);
            }
        }

        int color[] = new int[v];
        Arrays.fill(color, -1);

        for (int i = 0; i < v; ++i) { // for disconnected graphs
            if (color[i] == -1) {
                if (!canPaintWithMcolorsHelper(i, color, adj, m)) {
                    System.out.println("Cannot paint with m colors");
                    return;
                }
                
            }
        }

        System.out.print("Can paint with m colors and they are : ");
        for(int c : color) {
            System.out.print(c + " ");
        }

    }

    private static boolean canPaintWithMcolorsHelper(int src, int[] color, ArrayList<ArrayList<Integer>> adj, int m) {

        Queue<Integer> q = new LinkedList<>();
        Set<Integer> visited = new HashSet<>(); //Need to have a visited. Not required for Bipartite
        int maxColorsUsed = 1;

        color[src] = 0;
        q.add(src);
        visited.add(src);

        while (!q.isEmpty()) {
            int cur = q.poll();
            int curColor = color[cur];

            for (int ne : adj.get(cur)) {
                if (color[ne] == curColor) {
                    color[ne]++;
                }
                maxColorsUsed = Math.max(maxColorsUsed, Math.max(curColor, color[ne]));
                if(maxColorsUsed > m) {
                    return false;
                }
                if(!visited.contains(ne)) {
                    visited.add(ne);
                    q.add(ne);
                }

            }

        }

        return true;
    }

    private static void isBipartite() {
        int graph[][] = { { 0, 1, 0, 1 }, { 1, 0, 1, 0 }, { 0, 1, 0, 1 }, { 1, 0, 1, 0 } };
        int v = 4;

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < v; ++i) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < graph.length; ++i) {
            for (int j = 0; j < graph[0].length; ++j) {
                // > 0 because code will work in case g[i][j] represents weight.
                // usually g[i][j] = 1 means there is edge. and we check g[i][j] ==1
                if (graph[i][j] > 0)
                    adj.get(i).add(j);
            }
        }
        int color[] = new int[v];
        Arrays.fill(color, -1);

        for (int i = 0; i < v; ++i) { // for disconnected graphs
            if (color[i] == -1) {
                if (!isBipartiteHelper(i, color, adj)) {
                    System.out.println("Not a Bipartite graph");
                    return;
                }
                
            }
        }

        System.out.println("It is Bipartite graph");
    }

    public static boolean isBipartiteHelper(int src, int color[], ArrayList<ArrayList<Integer>> adj) {
        Queue<Integer> q = new LinkedList<>();

        // Visited not required for Bipartite

        color[src] = 1;
        q.add(src);

        while (!q.isEmpty()) {
            int cur = q.poll();
            int curColor = color[cur];

            for (Integer ne : adj.get(cur)) {
                if (color[ne] == -1) {
                    color[ne] = 1 - curColor;
                    q.add(ne);
                } else if (color[ne] == curColor) {
                    return false;
                }
            }

        }

        return true;
    }
}
