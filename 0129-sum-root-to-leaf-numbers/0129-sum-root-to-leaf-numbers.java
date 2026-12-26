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
    public int sumNumbers(TreeNode root) {
        return dfs(root , 0 , 0);
    }
    
    int dfs(TreeNode root , int currSum , int maxSum){
        if(root == null) return 0;

        int left = dfs(root.left , currSum*10 + root.val , maxSum);
        int right = dfs(root.right , currSum*10 + root.val , maxSum);

        // Reached a leaf
        if(root.left == null && root.right == null){
            maxSum += (currSum*10 + root.val);
        }

        return maxSum + left + right;
    }
}