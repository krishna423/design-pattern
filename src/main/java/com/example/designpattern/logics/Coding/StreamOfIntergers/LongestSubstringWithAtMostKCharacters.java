package com.example.designpattern.logics.Coding.StreamOfIntergers;

import java.util.HashMap;
import java.util.Map;

public class LongestSubstringWithAtMostKCharacters {


    public static int kDistinctChar(String s, int k) {
        //your code goes here
        Map<Character,Integer> mp = new HashMap<>();
        int forwardPointer=0;
        int backwardPointer = 0;
        int maxLength =-1;

       while(forwardPointer < s.length()){
           Character ch = s.charAt(forwardPointer);

           mp.put( ch, mp.getOrDefault(ch,0)+1 );

           //Maintain window size
           while (mp.size()>k){
               //aaabbbaaaacc a-6,b-2,c-2

               Character deteteCharFromLast = s.charAt(backwardPointer++);
               int currentCount = mp.getOrDefault(deteteCharFromLast,0);
               if(currentCount==1){
                   mp.remove(deteteCharFromLast);
               }else{
                   mp.put(deteteCharFromLast,currentCount-1);
               }
           }

           maxLength = Math.max(maxLength, forwardPointer-backwardPointer+1 );
           forwardPointer++;
       }
        return maxLength;
    }

    public static void main(String[] args) {
        String s = "abcddefg";

        //Create an instance of Solution class

        int res = kDistinctChar(s, 3);
        System.out.println(res);
    }
}
