package com.example.designpattern.logics.Coding.Tree;

import java.util.HashMap;
import java.util.Map;

public class TwoSumTree {


    public static void main(String[] args) {

        String arr [] = {"5", "3", "6", "2", "4", "N", "7"};
        int k = 9;

        Node rootNode =  BinaryTreeUtility.buildTree(arr);

        boolean ans = calculateTwoSum(rootNode, k);
        System.out.println(ans);

    }

    private static boolean calculateTwoSum(Node rootNode, int k) {

        HashMap<Integer,Integer> map = new HashMap<>();

        inorder(rootNode, map);

        for(Map.Entry<Integer,Integer> mp : map.entrySet()){
            int key = mp.getKey();
            int value= mp.getValue();

            if(map.containsKey(k-key)){
                if(key == k/2){
                    if(value>1){
                        return true;
                    }
                }else{
                    return true;
                }
            }

        }
        return false;
    }

    private static void inorder(Node rootNode, HashMap<Integer, Integer> map) {

        if(rootNode == null) return;

        int freq = map.getOrDefault(rootNode.data,0);
        freq++;

        map.put(rootNode.data, freq);
        inorder(rootNode.left, map);
        inorder(rootNode.right, map);

    }


}
