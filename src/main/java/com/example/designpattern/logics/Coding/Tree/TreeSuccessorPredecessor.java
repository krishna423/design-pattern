package com.example.designpattern.logics.Coding.Tree;

import java.util.ArrayList;
import java.util.List;

public class TreeSuccessorPredecessor {


    public static void main(String[] args) {
        String [] arr = {"5", "2", "10", "1", "4", "7", "12"};
        int k=10;

        Node rootNode = BinaryTreeUtility.buildTree(arr);
        List<Integer> ans = succPredBST(rootNode, k);
        System.out.println(ans.get(0) + " " + ans.get(1));
    }

    static List<Integer> succPredBST(Node root, int key) {
        //your code goes here
        List<Integer> ans = new ArrayList<>();

        List<Integer> tempAns = new ArrayList<>();
        inorder(root,tempAns);

        int keyIndex=-1;
        for (int i = 0; i < tempAns.size(); i++) {
            if(key == tempAns.get(i)){
                keyIndex = i;
                break;
            }
        }
        int pre = keyIndex ==0 ? -1 : tempAns.get(keyIndex-1);
        int succ = keyIndex == tempAns.size()-1 ? -1 : tempAns.get(keyIndex+1);

        ans.add(pre);
        ans.add(succ);
        return ans;
    }

    static void inorder(Node root, List<Integer> tempArray) {
        //your code goes here

        if(root == null) return;

        inorder(root.left, tempArray);
        tempArray.add(root.data);
        inorder(root.right, tempArray);
    }

}
