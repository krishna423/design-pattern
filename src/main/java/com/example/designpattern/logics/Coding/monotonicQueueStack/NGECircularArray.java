package com.example.designpattern.logics.Coding.monotonicQueueStack;

import java.util.Stack;

public class NGECircularArray {


    static int[]  findNGE(int[] arr){
        int[] ans  = new int[arr.length];
        ans[arr.length-1]=-1;

        for (int i = 0; i < arr.length-1; i++) {
            int maxi =-1;
            for (int j = i+1; j < ans.length ; j++) {

                if(arr[i]<arr[j]){
                    maxi=arr[j];
                    break;
                }
            }
            ans[i]=maxi;
        }
        return ans;
    }


    //Monotonic stack
    //Decreasing stack
    static int[] findNgeOptimized(int[] arr){
        int[] ans  = new int[arr.length];
        //ans[arr.length-1]=-1;

        Stack<Integer> st = new Stack<>();


        for (int i = 2*arr.length-1; i>=0; i--) {

            int index = i%arr.length;

            //remove smaller elements
            while(!st.empty() && st.peek() <= arr[index]){
                st.pop();
            }

            //get Next Greater element
            if(i< arr.length) {
                if (st.empty()) {
                    ans[index] = -1;
                } else {
                    ans[index] = st.peek();
                }
            }

            //Push in stack
            st.push(arr[index]);
        }

        return ans;
    }






    public static void main(String[] args) {
        int [] arr = {3, 10, 4, 2, 1, 2, 6, 1, 7, 2, 9};


        //int [] ans = findNGE(arr);
        int [] ans = findNgeOptimized(arr);
        for (int i = 0; i < ans.length; i++) {
            System.out.print(ans[i] + " ");
        }
    }
}
