package com.example.designpattern.logics.Coding.monotonicQueueStack;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Stack;

public class NGE {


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

        for (int i = arr.length-1; i>=0; i--) {

            //remove smaller elements
            while(!st.empty() && st.peek() <= arr[i]){
                st.pop();
            }

            //get Next Greater element
            if(st.empty()){
               ans[i]=-1;
            }else{
                ans[i] = st.peek();
            }

            //Push in stack
            st.push(arr[i]);
        }
        return ans;
    }






    public static void main(String[] args) {
        int [] arr = {1, 3, 2, 4};


        //int [] ans = findNGE(arr);
        int [] ans = findNgeOptimized(arr);
        for (int i = 0; i < ans.length; i++) {
            System.out.print(ans[i] + " ");
        }
    }
}
