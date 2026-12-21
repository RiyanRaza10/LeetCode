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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if(p == null || q == null) return p == null && q == null;

        Queue<TreeNode> q1 = new ArrayDeque<>();
        Queue<TreeNode> q2 = new ArrayDeque<>();
        q1.offer(p);
        q2.offer(q);

        while(!q1.isEmpty() && !q2.isEmpty()){
            int sz1 = q1.size();
            int sz2 = q2.size();

            if(q1.size() != q2.size()) return false;

            for(int i=0 ; i<sz1 ; i++){
                TreeNode currQ1 = q1.poll();
                TreeNode currQ2 = q2.poll();

                if(currQ1.val != currQ2.val) return false;
                if((currQ1.left != null && currQ2.left == null) || (currQ1.left == null && currQ2.left != null) || (currQ1.right != null && currQ2.right == null) || (currQ1.right == null && currQ2.right != null)) return false;

                if(currQ1.left != null) {
                    q1.offer(currQ1.left);
                    q2.offer(currQ2.left);
                }

                if(currQ1.right != null) {
                    q1.offer(currQ1.right);
                    q2.offer(currQ2.right);
                }

            }
        }

        return true;
    }
}