package com.example.explore;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

public class Rough {

    static Comparator<Integer> compare = new Comparator<>() {
        public int compare(Integer x, Integer y) {
            String a = Integer.toString(x);
            String b = Integer.toString(y);
            String ab = a.concat(b);
            String ba = b.concat(a);

            return ba.compareTo(ab);

        }
    };
    public static void main(String[] args) {
        Integer arr[] = new Integer [] {54, 546, 548, 60};
        List<Integer> list = new ArrayList<>(Arrays.asList(arr));
        List<Integer> l = new ArrayList<>(List.of(arr));
        int arr2[] = new int[] {5, 5, 10, 100, 10, 5};
        int arr1[] = new int [] {54, 546, 548, 60};
        Arrays.sort(arr1);
       
    
        // 1
        // sortByFrequency(l);
        
        // 2 max sum when num no 2 elements are adjacent
        // maxSumNoAdjacentElement(arr2);

        // 3
        // findMaxRepeatingElementInConstantSpace();

        // 4
        // maxSumPathInTwoArrays();

    }

    private static void maxSumPathInTwoArrays() {
        int arr1[] = {2, 3, 7, 10, 12};
        int arr2[] = {1, 5, 7, 8};

        int m = arr1.length;
        int n = arr2.length;
        int i = 0;
        int j = 0;

        int sum1 = 0;
        int sum2 = 0;
        int result = 0;

        while (i < m && j < n) {
            if (arr1[i] < arr2[j]) {
                sum1+= arr1[i++];
            }
            else if (arr1[i] > arr2[j]) {
                sum2+= arr2[j++];
            }
            else {

                result+= Integer.max(sum1, sum2);
                sum1 = 0;
                sum2 = 0;

                while (i < m && j < n && arr1[i] == arr2[j]) {
                    result+= arr1[i++];
                    j++;
                }
            }

        }

        while (i < m) {
            sum1+= arr1[i++];
        }

        while (j < n) {
            sum2+= arr2[j++];
        }

        result+= Integer.max(sum1, sum2);

        System.out.println(result);

    }

    private static void findMaxRepeatingElementInConstantSpace() {
        // the array contains numbers in the range from 0 to k-1 where k is a positive integer and k <= n.
        // int arr[] = {1, 2, 2, 2, 0, 2, 0, 2, 3, 8, 0, 9, 2, 3};
        int arr[] = {1, 0, 0, 2, 3, 8, 0, 9, 2, 3};
        int k = 10;
        int n = arr.length;

        for (int i = 0; i < n; ++i) {
            int value = arr[i] % k;
            arr[value] = arr[value] + k;
        }

        int max = arr[0];
        int index = 0;
    
        for (int i = 1; i < n; ++i) {
            // when we find the max, that index is the actual number that was repeated more. 
            if (arr[i] > max) {
                max = arr[i];
                index = i;
            }
        }

        // max repeating element will be the index value.
        System.out.println(index);

    }

    private static void maxSumNoAdjacentElement(int[] arr) {
        // {5, 5, 10, 100, 10, 5}
        int dp[] = new int[arr.length];
        dp[0] = arr[0];
        System.out.print(dp[0] + " ");
        for (int i = 1; i < arr.length; ++i) {
            dp[i] = Math.max(dp[i-1], ((i>=2) ? dp[i-2] : 0) + arr[i]);
            System.out.print(dp[i] + " ");
        }
        // System.out.println();
        // System.out.println(dp[arr.length-1]);

        // or below logic
        int inc = arr[0];
        int exc = 0;
        int excNew;
        for (int i = 1; i < arr.length; ++i) {
            
            excNew = Math.max(inc, exc);
            inc = exc + arr[i];
            exc = excNew;
            System.out.println("inc " + inc + " excNew " + excNew);
        }
    }

    private static void sortByFrequency(List<Integer> list) {
        Map<Integer, Integer> countMap = new HashMap<>();
        for (Integer i : list) {
            countMap.put(i, countMap.getOrDefault(i, 0) + 1);
        }
        Collections.sort(list, (x,y) -> {
            if (x.equals(y)) {
                return list.indexOf(x) - list.indexOf(y);
            }
            return Integer.compare(countMap.get(y), countMap.get(x));
        }); 
        System.out.println(list); 
        // Set<Integer> set = new HashSet<>(list);
        // System.out.println(set);
        PriorityQueue<Integer> pq = new PriorityQueue<>((x,y) -> {
            if (x.equals(y)) {
                return list.indexOf(x) - list.indexOf(y);
            }
            return Integer.compare(countMap.get(y), countMap.get(x));
        });

        for (Integer i : list) {
            pq.add(i);
        }
        System.out.println(pq);
        Set<Integer> set = new HashSet<>(pq);
        System.out.println(set);
    }

    private static void customSortAsString(List<Integer> arr) {
        Collections.sort(arr, compare);
        System.out.println(arr);      
    }
}
