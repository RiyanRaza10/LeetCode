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
    public List<Integer> largestValues(TreeNode root) {
        List<Integer> res = new ArrayList<>();

        if(root == null) return res;

        Queue<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        res.add(root.val);

        while(!q.isEmpty()){
            int currLvlSize = q.size();
            int maxVal = Integer.MIN_VALUE;

            while(currLvlSize-- > 0){
                TreeNode curr = q.poll();

                if(curr.left != null) {
                    q.offer(curr.left);
                    maxVal = Math.max(maxVal , curr.left.val);
                }
                if(curr.right != null){
                    q.offer(curr.right);
                    maxVal = Math.max(maxVal , curr.right.val);
                }
            }

            res.add(maxVal);
        }
        
        res.removeLast();
        return res;
    }
}