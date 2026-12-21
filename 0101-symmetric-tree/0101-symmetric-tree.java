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
    public boolean isSymmetric(TreeNode root) {
        Queue<TreeNode> q = new ArrayDeque<>();
        q.offer(root);

        while(!q.isEmpty()){
            int currSize = q.size();
            List<Integer> currLevel = new ArrayList<>();

            for(int i=0 ; i<currSize ; i++){
                TreeNode curr = q.poll();

                if(curr.left != null){
                    q.offer(curr.left);
                    currLevel.add(curr.left.val);
                }
                else currLevel.add(null); // If TreeNode doesnt exist , add null;

                if(curr.right != null){
                    q.offer(curr.right);
                    currLevel.add(curr.right.val);
                }
                else currLevel.add(null);
            }

            // Check if it reads same like a palindrome
            for(int i=0 ; i<currLevel.size()/2 ; i++){
                if(currLevel.get(i) != currLevel.get(currLevel.size()-i-1)) return false;
            }
        }

        return true;
    }
}