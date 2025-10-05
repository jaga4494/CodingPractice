import java.util.*;

public class IntervalType {
    public static void main(String args[]) {
        // mergeIntervals();
        // intersection();
        // insertInterval();
        // minNumberOfConferenceRooms();
        // for max number of non overlapping question, sort by end times.
    }

    private static void minNumberOfConferenceRooms() {

        int [][] a = new int[][]{{0,30}, {5, 10}, {15,20}};

        Arrays.sort(a, (x,y) -> Integer.compare(x[0], y[0]));

        PriorityQueue<int []> pq = new PriorityQueue<>((x,y) -> (x[1] - y[1])); // sort by end times

        pq.add(a[0]);

        for(int i=1;i<a.length; ++i) {
            int prev[] = pq.poll();
            int cur[] = a[i];
            if(prev[1] >= cur[0]) {
                pq.add(prev);
                pq.add(cur);

            } else {
                prev[1] = cur[1];
                pq.add(prev);
            }
        }

        System.out.println("no of rooms " + pq.size());


    }

    private static void insertInterval() {
        int [][] a = new int[][]{{1,2}, {3,5}, {6,7}, {8,10}, {12,16}};
        int newInterval[] = new int[]{4,8};

        ArrayList<int[]> result = new ArrayList<>();

        Arrays.sort(a, (x,y) -> Integer.compare(x[0], y[0]));

        for(int i[] : a) {
            if(newInterval[1] < i[0]) {
                result.add(newInterval);
                newInterval = i;
            } else if(newInterval[0] > i[1]) {
                result.add(i);
            } else if(newInterval[0] <= i[1]) {
                newInterval[0] = Math.min(newInterval[0], i[0]);
                newInterval[1] = Math.max(newInterval[1], i[1]);

            }

        }

        result.add(newInterval);// always add at last

        for(int[] r: result) {
            System.out.println(r[0] + "  " + r[1]);
        }


    }

    private static void intersection() {
        int [][] a = new int[][]{{5,10}, {0,2}, {13,23}, {24,25}};
        int [][] b = new int[][]{{1,5}, {8,12}, {15,24}, {25,26}};

        ArrayList<int[]> result = new ArrayList<>();

        Arrays.sort(a, (x,y) -> Integer.compare(x[0], y[0]));
        Arrays.sort(b, (x,y) -> Integer.compare(x[0], y[0]));

        int i=0, j=0;
        while(i< a.length && j < b.length) {
            int lo = Math.max(a[i][0], b[j][0]);
            int hi = Math.min(a[i][1], b[j][1]);

            if(lo <= hi) {
                result.add(new int[]{lo,hi});
            }

            if(a[i][1] < b[j][1]) {
                i++;
            } else {
                j++;
            }

        }

        for(int[] r: result) {
            System.out.println(r[0] + "  " + r[1]);
        }

    }

    private static void mergeIntervals() {
        int [][] intervals = new int[][]{{2,6}, {1,3}, {8,10}, {15,18}};

        //can use comparator like this also
        // Comparator<int[]> comparator = new Comparator<int[]>(){
        //     public int compare(int[] a, int[] b) {
        //         return (a[0]-b[0]);
        //     }
        // };
        // Arrays.sort(intervals, comparator);

        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0], b[0]));
        
        ArrayList<int[]> result = new ArrayList<>();

        int[] prevInterval = intervals[0];

        for(int[] i: intervals) {
            if(i[0] > prevInterval[1]) {
                result.add(prevInterval);
                prevInterval = i;
            } else {
                int end = Math.max(i[1], prevInterval[1]);
                prevInterval[1] = end;
            }
        }
        result.add(prevInterval); // always add at last

        //if need to retuen as intervals, then
        // return result.toArray(new int[result.size()][]);
        for(int[] i: result) {
            System.out.println(i[0] + "  " + i[1]);
        }
    }
}
