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
    public boolean isCompleteTree(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        res.add(Arrays.asList(root.val));

        Queue<TreeNode> q = new ArrayDeque<>();
        q.offer(root);

        while(!q.isEmpty()){
            int currLvlSize = q.size();
            List<Integer> list = new ArrayList<>();

            for(int i=0 ; i<currLvlSize ; i++){
                TreeNode curr = q.poll();

                if(curr.left != null){
                    q.offer(curr.left);
                    list.add(curr.left.val);
                }
                else list.add(null);

                if(curr.right != null){
                    q.offer(curr.right);
                    list.add(curr.right.val);
                }

                else if(!q.isEmpty()) list.add(null);
            }
            
            if(!q.isEmpty()) res.add(new ArrayList<>(list));
        }

        for(int i=0 ; i<res.size() ; i++){

            // Not the last row
            if(i != res.size()-1){
                for(int j=0 ; j<res.get(i).size() ; j++){
                    if(res.get(i).get(j) == null) return false;
                }
            }

            // Last row
            else{
                while(res.get(i).size() > 0 && res.get(i).get(res.get(i).size()-1) == null) res.get(i).remove(res.get(i).size()-1);
                
                for(int j=0 ; j<res.get(i).size() ; j++){
                    if(res.get(i).get(j) == null) return false;
                }
            }
        }

        return true;
    }
}