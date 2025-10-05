package com.example.explore;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

public class subarray {
    public static void main(String[] args) {
        // int arr[] = new int[] {-2, -3, 4, -1, -2, 1, 5, -3};
        int arr[] = new int[] {-2, -3, -4, -1, -2, -1, -5, -3};
        // largestSumContiguousSubarray(arr);
        // subArrayOfSizeKWithLeastAverage();
        // maxSumIncreasingSubsequence();
        // findMinLengthUnsortedSubarrayToSortCompleteArray();
        // countSubarrayWithSumK();
        // subarrayOfSizeKWithGivenSum();
        // printAllSubarrayWithSumK();
        // longestSubarrayHavingSumK();

    }
    

    private static void longestSubarrayHavingSumK() {
        // int a[] = new int[] {-5, 8, -14, 2, 4, 12};
        // int k = -5;
        int a[] = new int[] {10, 5, 2, 7, 1, 9};
        int k = 15;
        // 10 15 17 24 25 34

        int n = a.length;

        Map<Integer, Integer> map = new HashMap<>();
        int maxLen = -1;
        int sum = 0;

        for (int i =0; i < n; ++i) {
            sum+= a[i];
            if (sum == k) {
                maxLen = i + 1;
            }

            if (map.containsKey(sum - k)) {
                maxLen = Math.max(maxLen, i - map.get(sum - k));
            }

            if (!map.containsKey(sum)) {
                map.put(sum, i);
            }
            
        }

        System.out.println("maxLen = " + maxLen);


    }


    private static void printAllSubarrayWithSumK() {
        // int a[] = {1, 4, 3, 2, -5, 5};
        int a[] = {5, 1, 4, 3, 2, -5};
        int n = a.length;
        int k = 0;

        int curSum = 0;
        Map<Integer, List<Integer>> map = new HashMap<>();
        for (int i =0; i < n; ++i) {
            curSum+= a[i];
            if (map.containsKey(curSum - k)) {
                for (Integer idx: map.get(curSum - k)) {
                    System.out.println( (idx + 1) + " " + i);
                }
            }

            if (curSum == k) {
                System.out.println( "0 " + i);
            }
            List<Integer> list = map.getOrDefault(curSum, new ArrayList<>());
            list.add(i);
            map.put(curSum, list);
        }

    }

    
    private static void subarrayOfSizeKWithGivenSum() {
        int a[] = {1, 4, 2, 10, 2, 3, 1, 0, 20};
        int n = a.length;
        int k = 4;
        int targetSum = 18;

        int sum = 0;

        for (int i = 0; i < k; ++i) {
            sum+= a[i];
        }

        if (sum == targetSum) {
            System.out.println("Yes");
        }

        for (int j = k; j < n; ++j) {
            sum = sum + a[j] - a[j-k];
            if (sum == targetSum) {
                System.out.println("Yes");
            }
        }
    }

    private static void countSubarrayWithSumK() {
        int a[] = {1, 4, 3, 2, -5, 5}; //1,4 -- 3,2 -- 1,4,3,2,-5 -- 3,2,-5,5 -- 5
        int n = a.length;
        int k = 5;

        Map<Integer, Integer> map = new HashMap<>();
        map.put(0,1);
        int sum = 0;
        int count = 0;

        for (int i =0; i < n; ++i) {
            sum+= a[i];
            if (map.containsKey(sum - k)) {
                count+= map.get(sum - k);
            }
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        System.out.println("count " + count);

    }


    private static void findMinLengthUnsortedSubarrayToSortCompleteArray() {
        int a[] = {10, 12, 20, 30, 25, 40, 32, 31, 35, 50, 60};
        // int a[] = {10, 12, 20, 30};
        
        int n = a.length;

        int i = 0;
        while ((i < n - 1) && a[i] < a[i+1]) {
            ++i;
        }

        if (i == n - 1) {
            System.out.println("array is already sorted");
            return;
        }

        int j = n - 1;
        while ((j > 0) && a[j] > a[j-1]) {
            --j;
        }

        System.out.println("start and end are: " + i + "  " + j);

        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        for (int k = i; k <= j; ++k) {
            if (a[k] < min) {
                min = a[k];
            }

            if (a[k] > max) {
                max = a[k];
            }
        }

        int startIndex = i;

        for (int start = 0; start < i; ++start) {
            if (a[start] > min) {
                startIndex = start;
            }
        }

        int endIndex = j;
        for (int end = n - 1; end > j; --end) {
            if (a[end] < max) {
                endIndex = end;
            }
        }

        System.out.println("start and end are: " + startIndex + "  " + endIndex);

    }

    private static void maxSumIncreasingSubsequence() {
        int a[] = {1, 101, 2, 3, 100, 4, 5};
        int n = a.length;
        int mis[] = new int[n];

        for (int i = 0; i < n; ++i ) {
            mis[i] = a[i];
        }

        for (int i = 1; i < n; ++i ) {
            for (int j = 0; j < i; ++j ) {
                if (a[i] > a[j] && mis[i] < mis[j] + a[i]) {
                    mis[i] = mis[j] + a[i];
                }
            }
            
        }

        int max = mis[0];
        for (int i = 1; i < n; ++i ) {
            if (max < mis[i]) {
                max = mis[i];
            }
        }

        System.out.println("max sum " + max);

    }



    private static void subArrayOfSizeKWithLeastAverage() {
        // int a[] = {3, 7, 5, 20, -10, 0, 12};
        // int k = 2;
        int a[] = {3, 7, 90, 20, 10, 50, 40};
        int k = 3;
        int n = a.length;

        if (k == 0) {System.out.println("Invalid");}

        int resultSum = 0;
        
        for (int i = 0; i < k; ++i ) {
            resultSum += a[i];
        }
        int endIndex = k - 1;
        
        for (int i = k; i < n; ++i) {
            int newSum = resultSum - a[i - k] + a[i];
            if (newSum < resultSum) {
                resultSum = newSum;
                endIndex = i;
            }
        }

        System.out.println("Index between " + (endIndex - k + 1) + " " + endIndex);
    }

    private static void largestSumContiguousSubarray(int[] arr) {
        // int maxEndingHere = 0;
        // int maxSoFar = 0;
        // for(int i = 0; i < arr.length; ++i) {
        //     maxEndingHere = maxEndingHere + arr[i];
        //     if (maxEndingHere < 0) {
        //         maxEndingHere = 0;
        //     }
        //     maxSoFar = Math.max(maxEndingHere, maxSoFar);
        // }
        // System.out.println("largestSumContiguousSubarray: " + maxSoFar);

        int max_so_far = arr[0];
        int curr_max = arr[0];
        
        for (int i = 1; i < arr.length; i++)
        {
                curr_max = Math.max(arr[i], curr_max + arr[i]);//max of current ele and running sum(cur ele+ cur) 
                max_so_far = Math.max(max_so_far, curr_max);
        }
        System.out.println("largestSumContiguousSubarray: " + max_so_far);

    }
}
