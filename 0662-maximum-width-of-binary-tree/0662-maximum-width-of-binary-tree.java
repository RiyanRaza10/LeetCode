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
    public int widthOfBinaryTree(TreeNode root) {
        int maxWidth = 1;

        Queue<TreeNode> q = new ArrayDeque<>();
        Queue<Integer> posQ = new ArrayDeque<>(); // To store position of each node in its own level
        q.offer(root);
        posQ.add(1);

        while(!q.isEmpty()){
            int currLvlSize = q.size();
            List<Integer> list = new ArrayList<>();

            while(currLvlSize-- > 0){
                TreeNode curr = q.poll();
                int pos = posQ.poll();

                if(curr.left != null){
                    int newLeftPos = 2*(pos-1) + 1; // Predicted position of this node in a complete tree
                    q.offer(curr.left);
                    posQ.offer(newLeftPos);
                    list.add(newLeftPos);
                }
                if(curr.right != null){
                    int newRightPos = 2*(pos-1) + 2; // Predicted position of this node in a complete tree
                    q.offer(curr.right);
                    posQ.add(newRightPos);
                    list.add(newRightPos);
                }
            }

            if(!list.isEmpty()) maxWidth = Math.max(maxWidth , list.get(list.size()-1) - list.get(0) + 1);
        
        }

        return maxWidth;
    }
}