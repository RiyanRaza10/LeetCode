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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> res = new ArrayList<>();

        if(root == null) return res;

        ArrayDeque<TreeNode> q = new ArrayDeque<>();
        q.offer(root);

        while(!q.isEmpty()){
            int currLvlSize = q.size();
            res.add(q.peekLast().val);

            for(int i=0 ; i<currLvlSize ; i++){
                TreeNode curr = q.pollFirst();

                if(curr.left != null) q.offerLast(curr.left);
                if(curr.right != null) q.offerLast(curr.right);
            }
        }

        return res;
    }
}