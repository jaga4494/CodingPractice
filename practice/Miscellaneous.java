import java.util.*;
public class Miscellaneous {
    public static void main(String args[]) {
        medianOfSteamOfRunningIntegers();
    }

    private static void medianOfSteamOfRunningIntegers() {
        int a[] = new int[]{5,15,10,20,3};
        PriorityQueue<Integer> smaller = new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue<Integer> greater = new PriorityQueue<>();
        int n = a.length;

        smaller.add(a[0]);
        double med = a[0];
        System.out.print(a[0] + " ");
        for(int i=1; i< n; ++i) {
            int x = a[i];
            
            if(smaller.size() > greater.size()) {
                if(x > med) {
                    greater.add(x);
                } else {
                    greater.add(smaller.poll());
                    smaller.add(x);
                }
                med = (double) (smaller.peek() + greater.peek())/2;
            } else if(smaller.size() < greater.size()) {
                if(x > med) {
                    smaller.add(greater.poll());
                    greater.add(x);
                } else {
                    smaller.add(x);
                }
                med = (double) (smaller.peek() + greater.peek())/2;
            } else if(smaller.size() == greater.size()) {
                if(x < med) {
                    smaller.add(x);
                    med = (double) smaller.peek();
                } else {
                    greater.add(x);
                    med = (double) greater.peek();
                }
            }
            System.out.print(med + " ");
        }
        
    }
}
