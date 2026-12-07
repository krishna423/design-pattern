package com.example.designpattern.logics.Coding.monotonicQueueStack;

public class TrappingRainWater {


    public static int calculateRainWater(int [] heights){
        int result=0;
        int size = heights.length;

        for (int i = 1; i < size-1; i++) {
            int left_max=-1,right_max=-1;

            for (int j = i+1; j < size; j++) {
                right_max = Math.max(right_max,heights[j]);
            }

            for (int j = i-1; j >=0 ; j--) {
                left_max = Math.max(left_max,heights[j]);
            }
            result+= Math.max(0, Math.min(left_max,right_max)-heights[i]);

        }
        return result;
    }


    public static int calculateRainWaterUsingSpaceOptimized(int [] heights){
        int result=0;
        int size = heights.length;
        int []left_max = new int[size];
        int []right_max = new int[size];


        right_max[0]=heights[0];
        left_max[size-1]=heights[size-1];

        for (int j = 1; j < size; j++) {
            right_max[j] = Math.max(right_max[j-1],heights[j]);
        }

        for (int j = size-2 ; j >=0 ; j--) {
            left_max[j] = Math.max(left_max[j+1],heights[j]);
        }


        for (int i = 1; i < size-1; i++) {
            result+= Math.max(0, Math.min(left_max[i],right_max[i])-heights[i]);
        }
        return result;
    }




    public static int calculateRainWaterUsingTwoPointer(int [] heights){
        int result=0;
        int size = heights.length;

        int left_max=heights[0],right_max=heights[size-1];
        int l=1, r=size-1;

        while(l<=r){

            if(left_max<right_max){
                result += Math.max(0, left_max-heights[l]);
                left_max = Math.max(left_max,heights[l]);
                l++;
            }else{
                result += Math.max(0, right_max-heights[r]);
                right_max = Math.max(right_max,heights[r]);
                r--;
            }
        }
        return result;
    }






    public static void main(String[] args) {

        //int heights [] = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        int heights [] = {4, 2, 0, 3, 2, 5};
        int ans = calculateRainWaterUsingTwoPointer(heights);
        System.out.println(ans);

    }
}
