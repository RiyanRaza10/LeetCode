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
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if(root == null) return false;

        return preOrder(root , targetSum , 0);
    }

    boolean preOrder(TreeNode root , int targetSum , int curr){
        if(root == null) return false;

        boolean left = preOrder(root.left , targetSum , curr + root.val);
        boolean right = preOrder(root.right , targetSum , curr + root.val);

        if(root.left == null && root.right == null) return curr + root.val == targetSum;

        if(!left && !right) return false;

        return true;
    }
}