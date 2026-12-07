package com.example.designpattern.logics.Coding.StreamOfIntergers;

import java.util.HashMap;
import java.util.Map;

public class LongestNonRepeatingSubstring {


    static int longestNonRepeatingSubstring(char [] arr){

        Map<Character,Integer> map = new HashMap<>();
        int maxLength =-1;
        int startIndex =0;

        for (int i = 0; i < arr.length; i++) {
            int currentItemPreviousIndex = map.getOrDefault(arr[i],-1);

            //Find duplicates
            if(currentItemPreviousIndex > startIndex ){
                //current element is duplicate
                startIndex = currentItemPreviousIndex+1;
            }
            map.put(arr[i],i);
            maxLength = Math.max(maxLength, i-startIndex+1);

        }


        return maxLength;
    }


    public static void main(String[] args) {
        String k = "aaabbbccc";
        char [] input = k.toCharArray();

        System.out.println(longestNonRepeatingSubstring(input));

    }
}
