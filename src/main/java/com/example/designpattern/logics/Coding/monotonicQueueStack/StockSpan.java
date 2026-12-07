package com.example.designpattern.logics.Coding.monotonicQueueStack;

import java.util.Stack;

public class StockSpan {



    //Basic approach - o(N2)
    static int[] calculateStockSpan(int [] arr){

        int ans [] = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            int count=0;
            for (int j = i; j >=0 ; j--) {
                if(arr[j] <= arr[i]){
                    count++;
                }
            }
            ans[i]=count;
        }

        return  ans;
    }



    //120, 100, 60, 80, 90, 110, 115
    //0     1   2    3   4    5   6

    //index - 0      1          4
    //value - 120   100         90


    //i=0
    //0+1=1

    //i=1
    //i-st.peek() = 1-0=1

    //i=2
    //2-1=1

    // i=3
    // i-st.peek() == 3-1 = 2

    //i=4
    //4-1=3

    //i=5
    //i+1 = 6




    //monotonic stack - store index of elements in decreasing order
    static int[] calculateStockSpanOptimized(int [] arr){

        int ans [] = new int[arr.length];
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < arr.length; i++) {
            int count=0;

            // stack contains smaller element -- delete it
            //maintain decreasing order
            while(!st.empty() && arr[st.peek()]<=arr[i]){
                st.pop();
            }

            //After deletion-> Stack can empty or have some values (greater than values)
            if(st.empty()){
                count = i+1;
            }else{
                count = i-st.peek();
            }
            st.push(i);


            ans[i]=count;
        }

        return  ans;
    }




    public static void main(String[] args) {
        int arr[] = {120, 100, 60, 80, 90, 110, 115};
        //int arr[] = {15, 13, 12, 14, 16, 20};
        //int[] ans = calculateStockSpan(arr);
        int [] ans = calculateStockSpanOptimized(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.print( ans[i] + " ");
        }

    }
}
