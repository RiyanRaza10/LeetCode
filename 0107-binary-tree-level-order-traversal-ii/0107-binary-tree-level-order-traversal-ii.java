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
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();

        if(root == null) return res;

        res.add(Arrays.asList(root.val));
        Queue<TreeNode> q = new ArrayDeque<>();
        q.offer(root);

        while(!q.isEmpty()){
            int currLevelSize = q.size();
            List<Integer> currLevel = new ArrayList<>();

            for(int i=0 ; i<currLevelSize ; i++){
                TreeNode curr = q.poll();

                if(curr.left != null){
                    q.offer(curr.left);
                    currLevel.add(curr.left.val);
                }

                if(curr.right != null){
                    q.offer(curr.right);
                    currLevel.add(curr.right.val);
                }
            }

            if(!currLevel.isEmpty()) res.add(currLevel);
        }

        // Reverse all levels
        Collections.reverse(res);

        return res;
    }
}