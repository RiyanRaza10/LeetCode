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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> res = new ArrayList<>();
        dfs(root , targetSum , 0 , res , new ArrayList<>());
        return res;
    }

    void dfs(TreeNode root , int targetSum , int currSum , List<List<Integer>> res , List<Integer> curr){
        if(root == null) return;

        // Add curr val
        curr.add(root.val);

        dfs(root.left , targetSum , currSum + root.val , res , curr);
        dfs(root.right , targetSum , currSum + root.val , res , curr);

        // Found a valid combination at a leaf
        if(root.left == null && root.right == null && currSum + root.val == targetSum){
            res.add(new ArrayList<>(curr));
        }

        // Backtrack
        curr.remove(curr.size()-1);

    }
}