package com.example.designpattern.logics.Coding.String;

public class SubArrayWIthExactlyKOddNumbers {

    public static int numberOfSubarrays(int[] nums, int k) {

        int leftPointer = 0;
        int oddCount = 0;
        int prefixEven = 0;
        int result = 0;

        for (int rightPointer = 0; rightPointer < nums.length; rightPointer++) {

            if (nums[rightPointer] % 2 != 0) {
                oddCount++;
            }

            if (oddCount == k) {

                prefixEven = 0;

                // Count leading even numbers
                while (nums[leftPointer] % 2 == 0) {
                    prefixEven++;
                    leftPointer++;
                }

                result += prefixEven + 1;

                // Remove the first odd number
                leftPointer++;
                oddCount--;
            }
        }

        return result;
    }


    public static void main(String[] args) {
        int[] nums = {2, 2, 1, 2, 1};
        int k = 2;

        System.out.println(numberOfSubarrays(nums, k));

        //Valid subarrays are:
        //- [2, 2, 1, 2, 1]
        //- [2, 1, 2, 1]
        //- [1, 2, 1]
        //Answer = 3.
    }

}
