package Graph;

import java.util.*;

//210 leetcode
public class CourseSchedule {
    public static void main(String args[]) {
        int[][] pre = new int[][] { {1,0}, {2,0}, {3,1}, {3,2} };
        int n = 4;

        int[] indegree = new int[n];
        int[] topologicalOrder = new int[n];
        Map<Integer, List<Integer>> adj = new HashMap<>();

        for(int[] p : pre) {
            int src = p[1];
            int dest = p[0];

            adj.putIfAbsent(src, new ArrayList<>());
            List<Integer> al = adj.get(src);
            al.add(dest);
            adj.put(src, al);

            indegree[dest]++;
        }

        Queue<Integer> q = new LinkedList<>();


        for(int i=0;i<n;++i) {
            if(indegree[i] == 0) q.add(i);
        }
        int k =0;

        while(!q.isEmpty()) {

            int course = q.poll();
            topologicalOrder[k++] = course;

            if(adj.containsKey(course)) {
                for(Integer c: adj.get(course)) {
                    indegree[c]--;
                    if(indegree[c] == 0) {
                        q.add(c);
                    }
                }
            }

        }

        if(k == n) {
            for(int i=0;i<k; ++i) {
                System.out.println(topologicalOrder[i] + " ");
            }
        } else {
            System.out.println("Topological order not possible");
        }

    }
}
