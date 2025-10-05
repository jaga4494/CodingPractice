package Graph;

import java.util.*;

public class DetectCycle {
    int v;
    List<List<Integer>> adj;

    DetectCycle(int v) {
        this.v = v;
        this.adj = new ArrayList<>(v);

        for(int i=0;i<v;++i) {
            adj.add(new ArrayList<Integer>());
        }

    }

    private void addEdge(int a, int b) {
        adj.get(a).add(b);
    }

    private boolean undirectedDFS() {

        boolean visited[] = new boolean[v];

        for(int i=0;i<v;++i) {
            // if there is cycle starting any point, immediately return true
            if(!visited[i] && undirectedDFSUtil(i, visited, -1)) return true;
        }

        return false;

    }

    private boolean undirectedDFSUtil(int src, boolean[] visited, int parent) {
        visited[src] = true;

        for(Integer ne : adj.get(src)) {
            if(!visited[ne]) {
                if(undirectedDFSUtil(ne, visited, src)) {
                    return true;
                }
            }

            else if(ne != parent) {
                return true;
            }
        }

        return false;
    }

    private boolean directedDFS() {

        boolean visited[] = new boolean[v];
        boolean recStack[] = new boolean[v];

        for(int i=0;i<v;++i) {
            // if there is cycle iin atleast one DFC tree, immediately return true
            if(directedDFSUtil(i, visited, recStack)) return true;
        }


        return false;

    }

    private boolean directedDFSUtil(int src, boolean[] visited, boolean[] recStack) {
        if(recStack[src]) return true;

        if(visited[src]) return false;

        visited[src] = true;
        recStack[src] = true;

        for(Integer ne : adj.get(src)) {
            if(directedDFSUtil(ne, visited, recStack)) return true;
        }

        recStack[src] = false;
        return false;

    }

    public static void main(String args[]) {

        DetectCycle dc = new DetectCycle(5);

        dc.addEdge(0, 1);
        dc.addEdge(1, 2);
        // dc.addEdge(2, 1);
        // dc.addEdge(0, 3);
        // dc.addEdge(3, 4);

        // System.out.println(dc.undirectedDFS());

        DetectCycle dc1 = new DetectCycle(4);

        dc1.addEdge(0, 1);
        dc1.addEdge(0, 2);
        dc1.addEdge(1, 2);
        dc1.addEdge(2, 0);
        dc1.addEdge(2, 3);
        dc1.addEdge(3, 3);

        System.out.println(dc1.directedDFS());
    }
}
