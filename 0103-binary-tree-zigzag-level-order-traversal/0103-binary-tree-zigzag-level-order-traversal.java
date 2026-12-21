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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();

        if(root == null) return res;

        List<Integer> first = new ArrayList<>();
        first.add(root.val);
        res.add(first);

        int level = 1;
        Queue<TreeNode> q = new ArrayDeque<>();
        q.offer(root);

        while(!q.isEmpty()){
            int currSize = q.size();
            List<Integer> list = new ArrayList<>();
            level++;

            for(int i=0 ; i<currSize ; i++){
                TreeNode curr = q.poll();

                if(curr.left != null) {
                    q.offer(curr.left);
                    list.add(curr.left.val);
                }
                if(curr.right != null){
                    q.offer(curr.right);
                    list.add(curr.right.val);
                }
            }

            // Reverse values of every even level
            if(level%2 == 0) Collections.reverse(list);
            if(!list.isEmpty()) res.add(list);
        }

        return res;
    }
}