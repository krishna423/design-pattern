package com.example.designpattern.logics.Coding.StreamOfIntergers;


import java.util.*;

public class KthLargetElementInStreamNaiveApproach {

    List<Integer> list = null;
    int k =-1;
    public KthLargetElementInStreamNaiveApproach(int k, int[] nums) {

        this.list = new ArrayList<>();
        this.k = k;

        for (int i = 0; i < nums.length; i++) {
            list.add(nums[i]);
        }
        Collections.sort(list);

    }

    public int add(int val) {
        list.add(-1);
        int size = list.size();

        for(int i=size-2;i>=0;i--){
            if(list.get(i) >val ){
                list.set(i+1, list.get(i));
            }else{
                list.set(i+1,val);
                break;
            }
        }

//        System.out.println( "len " + list.size() );
//        for (int i = 0; i < list.size(); i++) {
//            System.out.print(" " + list.get(i));
//        }
//        System.out.println("");
        return list.get(list.size()-k);

    }

    public static void main(String[] args) {
//        int[] nums = {1,2,3,4};
//        int k = 3;
//        KthLargetElementInStreamNaiveApproach kthLargetElementInStream = new KthLargetElementInStreamNaiveApproach(k, nums);
//        System.out.println(kthLargetElementInStream.add(5));
//        System.out.println(kthLargetElementInStream.add(2));
//        System.out.println(kthLargetElementInStream.add(7));


        int[] nums = {5,5,5,5};
        int k = 2;
        KthLargetElementInStreamNaiveApproach kthElementInStream = new KthLargetElementInStreamNaiveApproach(k, nums);
        System.out.println(kthElementInStream.add(2));
        System.out.println(kthElementInStream.add(6));
        System.out.println(kthElementInStream.add(60));
    }




}
