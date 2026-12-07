package com.example.designpattern.logics.Coding.StreamOfIntergers;

import java.util.Comparator;
import java.util.PriorityQueue;

public class FindMedianFromDataStream {

    PriorityQueue<Integer> pqMax ;
    PriorityQueue<Integer> pqMin;
    boolean oddValue ;

    public FindMedianFromDataStream() {
            pqMin = new PriorityQueue<>(Comparator.naturalOrder());
            pqMax = new PriorityQueue<>(Comparator.reverseOrder());
            oddValue = true;
    }

    public void addNum(int num) {

        if(pqMax.size()==0){
            pqMax.add(num);
            return;
        }

        if(num < pqMax.peek()){
            pqMax.add(num);
        }else{
            pqMin.add(num);
        }

        int maxSize = pqMax.size();
        int minSize = pqMin.size();

        if(maxSize > minSize+1){
            pqMin.add(pqMax.poll());
        }

        if(maxSize < minSize){
            pqMax.add(pqMin.poll());
        }
    }

    public double findMedian() {
        double ans;
        int maxSize = pqMax.size();
        int minSize = pqMin.size();
        int totalSize = maxSize + minSize;
        if(totalSize %2 !=0){
            ans = pqMax.peek();
        }else{
            ans = ((double)pqMin.peek() + (double)pqMax.peek())/2.0;
        }
        return ans;
    }

    public static void main(String[] args) {

//        FindMedianFromDataStream fromDataStream = new FindMedianFromDataStream();
//        fromDataStream.addNum(1);
//        fromDataStream.addNum(2);
//        fromDataStream.addNum(3);
//        System.out.println(fromDataStream.findMedian());


        FindMedianFromDataStream fromDataStream = new FindMedianFromDataStream();
        fromDataStream.addNum(1);
        fromDataStream.addNum(6);
        System.out.println(fromDataStream.findMedian());
        fromDataStream.addNum(3);
        System.out.println(fromDataStream.findMedian());
    }
}

