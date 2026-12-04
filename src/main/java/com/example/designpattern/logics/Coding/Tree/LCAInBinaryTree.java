package com.example.designpattern.logics.Coding.Tree;

public class LCAInBinaryTree {


    public static void main(String[] args) {
        String arr [] = { "7", "1", "2", "8", "10", "4", "5", "N", "6"};
        int p= 2;
        int q=10;

        Node rootNode = BinaryTreeUtility.buildTree(arr);
        Node pNode = new Node(p,null,null);
        Node qNode = new Node(q,null,null);

        Node ans = lowestCommonAncestor(rootNode, pNode, qNode);
        System.out.println(ans.data);
    }



    public static Node lowestCommonAncestor(Node root, Node p, Node q) {
        //your code goes here

        if(root==null) return null;

        if(root.data==p.data || root.data==q.data) return root;

        Node left = lowestCommonAncestor(root.left,p,q);
        Node right = lowestCommonAncestor(root.right, p, q);

        if(left!=null && right!=null){
            return root;
        }
        if(left!=null){
            return left;
        }
        if(right!=null){
            return right;
        }
       return null;
    }
}
