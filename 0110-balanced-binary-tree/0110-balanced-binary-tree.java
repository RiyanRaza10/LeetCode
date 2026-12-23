/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public boolean isBalanced(TreeNode root) {
        return preOrder(root);
    }

    boolean preOrder(TreeNode root){
        if(root == null) return true;

        boolean l = preOrder(root.left);
        boolean r = preOrder(root.right);

        int left = height(root.left);
        int right = height(root.right);
        
        if(!l || !r) return false;
        
        return Math.abs(left - right) <= 1;
    }

    int height(TreeNode root){
        if(root == null) return 0;

        int left = 1 + height(root.left);
        int right = 1 + height(root.right);

        return Math.max(left , right);
    }
}