package com.example.designpattern.logics.Coding.StreamOfIntergers;


import java.util.Comparator;
import java.util.PriorityQueue;

public class KthLargetElementInStream {

    PriorityQueue<Integer> pq = null;
    int k =-1;
    public KthLargetElementInStream(int k, int[] nums) {

        this.pq = new PriorityQueue<>(k, Comparator.naturalOrder());
        this.k = k;

        PriorityQueue<Integer> pqTemp = new PriorityQueue<>(Comparator.reverseOrder());

        for (int i = 0; i < nums.length; i++) {
            pqTemp.add(nums[i]);
        }

        for (int i = 0; i < k; i++) {
            pq.add(pqTemp.poll());
        }

    }

    public int add(int val) {
        if(val <= pq.peek()){
            //ignored current value
            return pq.peek();
        }else{
            pq.poll(); //Create a space
            pq.add(val);
            return pq.peek();
        }

    }

    public static void main(String[] args) {
        int[] nums = {1,2,3,4};
        int k = 3;
        KthLargetElementInStream kthLargetElementInStream = new KthLargetElementInStream(k, nums);
        System.out.println(kthLargetElementInStream.add(5));
        System.out.println(kthLargetElementInStream.add(2));
        System.out.println(kthLargetElementInStream.add(7));


//        int[] nums = {5,5,5,5};
//        int k = 2;
//        KthElementInStream kthElementInStream = new KthElementInStream(k, nums);
//        System.out.println(kthElementInStream.add(2));
//        System.out.println(kthElementInStream.add(6));
//        System.out.println(kthElementInStream.add(60));
    }




}
