package com.example.designpattern.logics.Coding.StreamOfIntergers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AllAnagramSubstrings {

    // O(N)* klogK k= sbstring length
    // o(N)*26 + space 0(26)
    public static void main(String[] args) {
        String s ="cbaebabacd";
        String p = "abc";


        List<Integer> ans = findAllAnagramsSubstrings(s,p);
        for (int i = 0; i < ans.size(); i++) {
            System.out.println( ans.get(i) + " ");
        }

    }

    private static List<Integer> findAllAnagramsSubstrings(String s, String p) {
        List<Integer> ans = new ArrayList<>();

        if(s.length() < p.length()){
            return ans;
        }

        int freqTarget [] = new int[26];
        int[] windowSubStringFreq = new int[26];

        for (int i = 0; i < p.length(); i++) {
            freqTarget[p.charAt(i)-'a']++;
            windowSubStringFreq[s.charAt(i)-'a']++;
        }

        if(Arrays.equals(freqTarget,windowSubStringFreq)){
           ans.add(0);
        }
        //compare for 1st window

        int incomingIndex = p.length();
        int outgoingIndex = 0;

        for (int i = incomingIndex ; i < s.length(); i++) {
            windowSubStringFreq[s.charAt(i) - 'a']++;
            windowSubStringFreq[s.charAt(outgoingIndex) - 'a']--;

            outgoingIndex++;

            if (Arrays.equals(freqTarget, windowSubStringFreq)) {
                ans.add(outgoingIndex);
            }


        }
        return ans;

    }
}
