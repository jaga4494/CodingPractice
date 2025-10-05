package Graph;
import java.util.*;

class Graph {
    private int v;
    private LinkedList<Integer> adj[];

    Graph(int v) {
        this.v = v;
        adj = new LinkedList[v];

        for(int i=0;i<v; ++i) {
            adj[i] = new LinkedList<>();
        }
    }

    private void addEdge(int a, int b) {
        adj[a].add(b);
    }

    private boolean isReachableBFS(int s, int d) {
        
        Queue<Integer> q = new LinkedList<>();
        boolean visited[] = new boolean[v];
        q.add(s);
        visited[s] = true;

        while(!q.isEmpty()) {
            int src = q.poll();

            for(int neighbour: adj[src]) {
                if(neighbour == d) {
                    return true;
                }
                if(!visited[neighbour]) {
                    q.add(neighbour);
                    visited[neighbour] = true;
                }
            }
        }

        return false;

    }



    // DFS traversal.
    private void DFS(int src) {
        boolean visited[] = new boolean[v];

        // use for loop for disconnected graph and we are not using source index.
        // if connected, then src node makes sense. for loop not need and directly dfsUtil(src,visited)
        for(int i=0;i<v; ++i) { 
            if(!visited[i]) {
                dfsUtil(i, visited);
            }
        }
        

        return;
    }

    private void dfsUtil(int src, boolean[] visited) {
        visited[src] = true;
        System.out.print(src + " ");

        for(int n : adj[src]) {
            if(!visited[n]) {
                dfsUtil(n, visited);
            }
        }
    }

    public static void main(String args[]) {

        // 1 dest reachable from src

        int v = 4;
        Graph g = new Graph(v);
        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 2);
        g.addEdge(2, 0);
        g.addEdge(2, 3);
        g.addEdge(3, 3);
        // System.out.println("path from 1 to 3: " + g.isReachableBFS(1,3));
        // System.out.println("path from 3 to 1: " + g.isReachableBFS(3,1));

        // **********************************************************************
        
        // 2 DFS topological sort
        int v1 = 6;
        Graph1 g1 = new Graph1(v1);
        
        g1.addEdge(5, 2);
        g1.addEdge(5, 0);
        g1.addEdge(4, 0);
        g1.addEdge(4, 1);
        g1.addEdge(2, 3);
        g1.addEdge(3, 1);

        g1.topologicalSort();

    }
}

class Graph1 {
    int v;
    List<List<Integer>> adj;

    Graph1(int v) {
        this.v = v;

        adj = new ArrayList<>(v);

        for(int i=0;i<v;++i) {
            adj.add(new ArrayList<Integer>());
        }
        
    }

    public void addEdge(int a, int b) {
        adj.get(a).add(b);
    }

    public void topologicalSort() {
        boolean visited[] = new boolean[v];
        Stack<Integer> s = new Stack<>();

        for(int i=0;i<v;++i) {
            if(!visited[i]) {
                topologicalSortHelper(i, visited, s);
            }
        }
        while(!s.isEmpty()) {
            System.out.println(s.pop() + " ");
        }
    }
    

    private void topologicalSortHelper(int vertex, boolean[] visited, Stack<Integer> s) {
        visited[vertex] = true;

        for(Integer ne : adj.get(vertex)) {
            if(!visited[ne]) {
                topologicalSortHelper(ne, visited, s);
            }
        }
        s.push(vertex);
    }
}

