package com.example.designpattern.logics.Coding.StackQueue;

import java.util.ArrayDeque;
import java.util.Queue;

public class HitCounter {

    Queue<Integer> timestampQueue;
    int windowSize;
    public HitCounter() {
       timestampQueue = new ArrayDeque<>();
       windowSize = 300;
    }

    public void hit(int timestamp) {
        timestampQueue.add(timestamp);
    }

    public int getHits(int timestamp) {

        while(!timestampQueue.isEmpty()){
            if(timestampQueue.peek() <= timestamp-windowSize){
                timestampQueue.poll();
            }else{
                break;
            }
        }
        return timestampQueue.size();
    }


    public static void main(String[] args) {
        HitCounter hitCounter = new HitCounter();
        hitCounter.hit(1);    // hit at timestamp 1.
        hitCounter.hit(2);    // hit at timestamp 2.
        hitCounter.hit(3);    // hit at timestamp 3.
        System.out.println(hitCounter.getHits(4));  // get hits at timestamp 4, return 3.
        hitCounter.hit(300);   // hit at timestamp 300.
        System.out.println(hitCounter.getHits(300)); // get hits at timestamp 300, return 4.
        System.out.println(hitCounter.getHits(301)); // get hits at timestamp 300, return 4.

    }


}
