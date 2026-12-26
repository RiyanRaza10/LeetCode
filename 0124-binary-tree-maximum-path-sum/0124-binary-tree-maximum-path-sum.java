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
    int maxSum = -1234567;

    public int maxPathSum(TreeNode root) {
        dfs(root);
        return maxSum;
    }

    int dfs(TreeNode root){
        if(root == null) return -1234567; // Return any value less than -1000

        int left = dfs(root.left);
        int right = dfs(root.right);

        maxSum = Math.max(maxSum , root.val); // Take only root
        maxSum = Math.max(maxSum , Math.max(left , right)); // Take max of left,right subtree
        maxSum = Math.max(maxSum , Math.max(root.val + left , root.val + right)); // Take root + max(left,right) subtree
        maxSum = Math.max(maxSum , root.val + left + right); // Take root + left + right subtree

        return Math.max(root.val , root.val + Math.max(right , left)); // Take only root OR root + max(left , right) subtree
    }
}