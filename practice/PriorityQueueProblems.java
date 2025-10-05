import java.util.*;
public class PriorityQueueProblems {
    public static void main(String args[]) {
        // topKFrequentWords();
        kClosestPoints();

    }

    private static void kClosestPoints() {
        int points[][] = new int[][]{{3,3}, {5,-1}, {-2,4}};
        int k=2;

        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> (  (a[0]*a[0] + a[1]*a[1]) - (b[0]*b[0] + b[1]*b[1])));

        for(int[] i: points) {
            pq.add(i);
        }

        int result[][] = new int[k][2];
        int i=0;
        System.out.println("pq size " + pq.size());

        while(i < k){
            int cur[] = pq.poll();
            result[i][0] =  cur[0];
            result[i][1] =  cur[1];
            i++;
        }

        for(int cur[]: result) {
            System.out.println(cur[0] + "  " + cur[1]);
        }
    }

    private static void topKFrequentWords() {
        List<String> words = Arrays.asList("i", "love", "leetcode", "i", "love", "coding");
        int k =2;

        Map<String, Integer> map = new HashMap<>();

        for(String word: words) {
            map.put(word, map.getOrDefault(word, 0) +1);
        }

        // min heap
        PriorityQueue<String> pq = new PriorityQueue<>((a,b) -> map.get(a).equals(map.get(b)) ? a.compareTo(b) : map.get(a) - map.get(b));

        for(String s : map.keySet()) {
            pq.add(s);
            
            if(pq.size() > k) {
                pq.poll();
            }
        }

        while(!pq.isEmpty()) {
            System.out.println(pq.poll());
        }

    }
    
}
