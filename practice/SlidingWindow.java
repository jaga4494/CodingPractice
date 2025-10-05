import java.util.*;


public class SlidingWindow {
    public static void main(String args[]) {
        // longestSubstringAtmostKDistinctCharacters();
        // minWindowSubstringContainingAllCharOfAnotherString();
        // countOfSubarrayOfSumEqualToK();
        // printIndexesOfSubarrayOfSumEqualToK();
        // maxSizeSubarraySumEqualToK();
        // maxSumSubarray();// Largest Sum Contiguous Subarray - Kadane Algo
        // longestSubarrayThatHasContiguousElements();
        countNumberOfDistinctElementsInEveryWindowOfSizeK();
    }
    
    private static void countNumberOfDistinctElementsInEveryWindowOfSizeK() {
        int a[] = new int[] {1,2,1,3,4,2,3};
        int k = 4;

        Map<Integer, Integer> map = new HashMap<>();
        int n = a.length;

        for(int i=0;i<k;++i) {
            map.put(a[i], map.getOrDefault(a[i], 0) + 1);
        }
        System.out.println(map.size() + " ");

        for(int i = k; i < n; ++i) {
            
            if(map.containsKey(a[i-k])) {
                map.put(a[i-k], map.get(a[i-k]) - 1);
                if(map.get(a[i-k]) == 0) {
                    map.remove(a[i-k]);
                }
            }

            map.put(a[i], map.getOrDefault(a[i], 0) + 1);
            System.out.println(map.size());

        }
    }

    private static void longestSubarrayThatHasContiguousElements() {
        // can contain duplicate elemets. then use set. else no need.
        int arr[] = new int[] {10,12,12,10,12,11,10};
        int n= arr.length;
        int maxLength = 0;

        for(int i=0;i<n;++i) {
            Set<Integer> set = new HashSet<>();
            set.add(arr[i]);
            int min = arr[i], max = arr[i];
            for(int j= i + 1;j<n;++j) {
                if(set.contains(arr[j])) {
                    break;
                }
                set.add(arr[j]);
                min = Math.min(min, arr[j]);
                max = Math.max(max, arr[j]);
                if(max - min == j - i) {
                    maxLength = Math.max(maxLength, max - min + 1);
                }
            }

        }

        System.out.println("max contiguoug len is " + maxLength);
    }

    private static void maxSumSubarray() {
        int a[] = new int[]{-2,-3,4,-1,-2,1,5,-3};
        int maxSoFar = Integer.MIN_VALUE, maxEndingHere = 0, start =0, end = 0, s=0;

        for(int i=0;i<a.length;++i) {
            maxEndingHere = maxEndingHere + a[i];
            if(maxSoFar < maxEndingHere) {
                maxSoFar = maxEndingHere;
                start= s;
                end = i;
            }

            if(maxEndingHere < 0) {
                maxEndingHere = 0;
                s = i + 1;
            }
        }

        System.out.println("max sum subarray is " + maxSoFar + " from " + start + " to " + end );
    }

    private static void maxSizeSubarraySumEqualToK() {
        int a[] = new int[]{1, -1, 5, -2, 3};
        int k =3;

        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        int sum = 0, count =0, maxLen = -1;

        for(int i =0; i<a.length; ++i) {
            sum += a[i];
            if(map.containsKey(sum -k)) {
                int curLen = i - map.get(sum -k);
                maxLen = Math.max(maxLen, curLen);
            }
            if(!map.containsKey(sum)) {
                map.put(sum, i);
            }
            
        }

        System.out.println("max len = " + maxLen);

    }

    private static void printIndexesOfSubarrayOfSumEqualToK() {
        int a[] = new int[]{1, -2, 3};
        int k =1;

        Map<Integer, Integer> map = new HashMap<>();

        int sum = 0;

        for(int i =0; i<a.length; ++i) {
            sum += a[i];

            if(sum == k) {
                System.out.println("from: " + 0 + " " + i);
            }
            if(map.containsKey(sum - k)) {
                System.out.println("from: " + (map.get(sum-k) + 1) + " " + i);
            }

            map.put(sum, i);
        }


    }

    private static void countOfSubarrayOfSumEqualToK() { 
        // works for -ve numbers also. cannot use sliding window when we have -ve numbers
        int a[] = new int[]{1, -2, 3};
        int k =1;

        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        int sum = 0, count =0;

        for(int i =0; i<a.length; ++i) {
            sum += a[i];

            if(map.containsKey(sum - k)) {
                count+= map.get(sum - k);
            }

            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        System.out.println("count is " + count);

    }

    private static void minWindowSubstringContainingAllCharOfAnotherString() {
        String s = "ADOBECODEBANC";
        String t = "ABC";

        Map<Character, Integer> map = new HashMap<>();

        for(char c: t.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        int start =0, end =0, counter = t.length(), minLength = Integer.MAX_VALUE, minStart = 0;;

        while(end < s.length()) {
            char c = s.charAt(end);

            if(map.containsKey(c)) {
                
                if(map.get(c) >= 1) { // if there is atleast one occurence of that char

                    counter--;
                }
                map.put(c, map.get(c) - 1);
            }
            end++;

            while(counter == 0) {
                if(minLength > end - start) {
                    minLength = end - start;
                    minStart = start;
                }

                char startChar = s.charAt(start);
                if(map.containsKey(startChar)) {
                    

                    if(map.get(startChar) >= 0) {
                        counter++;
                    }
                    map.put(startChar, map.get(startChar) + 1);


                }
                start++;
            }


        }
        String result;

        System.out.println("start = " + minStart);
        
        if(minLength == Integer.MAX_VALUE || minLength + minStart > s.length()) {
            result = "";
        } else {
            result = s.substring(minStart, minStart + minLength);
        }

        System.out.println("min string: " + result);

    }

    private static void longestSubstringAtmostKDistinctCharacters() {
        String s = "ebeca"; int k =3;

        int start = 0, end =0, counter =0, maxLength = 0;
        int map[] = new int[256];

        while(end < s.length()) {
            char ch = s.charAt(end);
            if(map[ch] == 0) {
                counter++;
            }
            map[ch]++;

            end++;

            while(counter > k) {
                char startChar = s.charAt(start);
                if(map[startChar] == 1) {
                    counter--;
                }
                start++;
            }

            maxLength = Math.max(maxLength, end - start);


        }

        System.out.println("max length = " + maxLength);


    }
    
}
