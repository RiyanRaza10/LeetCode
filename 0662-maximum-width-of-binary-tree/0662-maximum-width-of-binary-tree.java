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

class Pair{
    TreeNode node;
    int pos;
    Pair(TreeNode node , int pos){
        this.node = node;
        this.pos = pos;
    }
}

class Solution {
    public int widthOfBinaryTree(TreeNode root) {
        int maxWidth = 1;

        Queue<Pair> q = new ArrayDeque<>();
        q.offer(new Pair(root , 1));

        while(!q.isEmpty()){
            int currLvlSize = q.size();
            List<Integer> list = new ArrayList<>();

            while(currLvlSize-- > 0){
                Pair p = q.poll();
                TreeNode curr = p.node;
                int pos = p.pos;

                if(curr.left != null){
                    int newLeftPos = 2*(pos-1) + 1; // Predicted position of this node in a complete tree
                    q.offer(new Pair(curr.left , newLeftPos));
                    list.add(newLeftPos);
                }
                if(curr.right != null){
                    int newRightPos = 2*(pos-1) + 2; // Predicted position of this node in a complete tree
                    q.offer(new Pair(curr.right , newRightPos));
                    list.add(newRightPos);
                }
            }

            if(!list.isEmpty()) maxWidth = Math.max(maxWidth , list.get(list.size()-1) - list.get(0) + 1);
        
        }

        return maxWidth;
    }
}