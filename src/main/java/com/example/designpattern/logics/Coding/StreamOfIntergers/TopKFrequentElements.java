package com.example.designpattern.logics.Coding.StreamOfIntergers;

import java.util.*;

public class TopKFrequentElements {


    public static int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> freqMap = new HashMap<>();
        int [] ans = new int[k];

        for (int i = 0; i < nums.length; i++) {
            freqMap.put( nums[i],freqMap.getOrDefault(nums[i],0)+1);
        }


// O(n*logn)
//        List<Map.Entry<Integer,Integer>> list = new ArrayList<>(freqMap.entrySet());
//        list.sort(Map.Entry.comparingByValue(Comparator.reverseOrder()));
//        for (int i = 0; i < k ; i++) {
//            ans[i] = list.get(i).getKey();
//        }

//O(k logK)
        PriorityQueue<Map.Entry<Integer,Integer>> pq = new PriorityQueue<>(Map.Entry.comparingByValue(Comparator.naturalOrder()));

        for (Map.Entry<Integer,Integer> entry : freqMap.entrySet()){
            if(pq.size() == k) {
                pq.add(entry);
                pq.poll();
            }else {
                pq.add(entry);
            }
        }

        int i=0;
        while(!pq.isEmpty()){
            ans[i++] = pq.poll().getKey();
        }

        // Your code goes here
        return ans;
    }

    public static void main(String[] args) {
         int nums [] = {1,1,1,2,2,3};
         int k = 2;
         int ans[] = topKFrequent(nums,k);

        for (int i = 0; i < k; i++) {
            System.out.print( ans[i] + " ");
        }
    }


}
