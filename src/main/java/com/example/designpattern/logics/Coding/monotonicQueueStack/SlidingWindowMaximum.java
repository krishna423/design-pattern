package com.example.designpattern.logics.Coding.monotonicQueueStack;

import java.util.ArrayDeque;
import java.util.Deque;

public class SlidingWindowMaximum {

    //two for loop - O(N*k)
    //1 for loop + hashMap for window + MaxPriorityQueue - 0(N*logK)
    //1 for loop + Deque ==> monotonic Queue --> O(3N) --> 0(N)
    // WHy index is required to stor rather than value
    // Because we need to get the startIndex of the window as well


    public static int[] maxSlidingWindow(int[] arr, int k) {
        int n = arr.length;

        int[] ans = new int[n-k+1];

        Deque<Integer> dp = new ArrayDeque<>();
        int ansIndex=0;
        for (int i = 0; i < n; i++) {

            //Maintain window
            if(!dp.isEmpty() && dp.peekLast() <= i-k){
                dp.pollLast();
            }

            //maintain decreasing order
            while (!dp.isEmpty() && arr[dp.peekFirst()] <= arr[i]){
                dp.pollFirst();
            }

            //put in queue
            dp.addFirst(i);

            //store result
            if(i>=k-1){
                ans[ansIndex++] = arr[dp.peekLast()];
            }


        }

        return ans;

    }


    public static void main(String[] args) {
        int nums[] = {4, 0, -1, 3, 5, 3, 6, 8};
        int k =3;

        int ans [] = maxSlidingWindow(nums,k);

        for (int i = 0; i < ans.length; i++) {
            System.out.print(ans[i] + " ");
        }
    }
}
