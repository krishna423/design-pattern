package com.example.designpattern.logics.Coding.StreamOfIntergers;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Queue;

public class FirstUniqueNumberInStream {

    HashMap<Integer,Integer> map ;
    Queue<Integer> queue;

    public FirstUniqueNumberInStream(int[] nums) {
        map = new HashMap<>();
        queue = new ArrayDeque<>();

        for (int i = 0; i < nums.length; i++) {
            updateMapAndQueue(nums[i]);
        }
    }

    public int showFirstUnique() {

        while(!queue.isEmpty()){
            int key = queue.peek();
            int freq = map.get(key);
            if(freq>1){
                queue.poll();
            }else{
                break;
            }
        }
        return queue.isEmpty() ? -1 : queue.peek();
    }

    public void add(int value) {
        updateMapAndQueue(value);
    }

    private void updateMapAndQueue(int key){
        int freq = map.getOrDefault(key,0);
        freq++;
        if(freq==1){
            queue.add(key);
        }
        map.put(key,freq);
    }

    public static void main(String[] args) {

        int [] nums = {2,3,5};
        FirstUniqueNumberInStream firstUniqueNumberInStream = new FirstUniqueNumberInStream(nums);
        System.out.println(firstUniqueNumberInStream.showFirstUnique());

        firstUniqueNumberInStream.add(5);
        System.out.println(firstUniqueNumberInStream.showFirstUnique());

        firstUniqueNumberInStream.add(2);
        System.out.println(firstUniqueNumberInStream.showFirstUnique());

        firstUniqueNumberInStream.add(3);
        System.out.println(firstUniqueNumberInStream.showFirstUnique());


    }
}
