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
    int row;
    int col;
    Pair(TreeNode n , int r , int c){
        this.node = n;
        this.row = r;
        this.col = c;
    }
}

class Solution {
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();

        // To store : col : (row , root.val)
        HashMap<Integer , List<List<Integer>>> map = new HashMap<>();

        // Put root in map
        map.put(0 , new ArrayList<>());
        map.get(0).add(Arrays.asList(0 , root.val));

        Queue<Pair> q = new ArrayDeque<>();
        q.offer(new Pair(root , 0 , 0));

        while(!q.isEmpty()){
            int currLvlSize = q.size();

            while(currLvlSize-- > 0){
                Pair p = q.poll();
                TreeNode curr = p.node;
                int cr = p.row;
                int cc = p.col;

                // Left child is at (cr+1 , cc-1)
                if(curr.left != null){
                    q.offer(new Pair(curr.left , cr+1 , cc-1));
                    if(!map.containsKey(cc-1)) map.put(cc-1 , new ArrayList<>());
                    map.get(cc-1).add(Arrays.asList(cr+1 , curr.left.val));
                }

                // Right child is at (cr+1 , cc+1)
                if(curr.right != null){
                    q.offer(new Pair(curr.right , cr+1 , cc+1));
                    if(!map.containsKey(cc+1)) map.put(cc+1 , new ArrayList<>());
                    map.get(cc+1).add(Arrays.asList(cr+1 , curr.right.val));
                }
            }
        }

        // Sort wrt columns
        List<Integer> allCols = new ArrayList<>(map.keySet());
        Collections.sort(allCols);

        for(int col : allCols){
            Collections.sort(map.get(col) , (a,b) -> {
                // Sort wrt rows
                if(a.get(0) != b.get(0)){
                    return a.get(0) - b.get(0);
                }

                // If rows are equal , sort wrt TreeNode values
                return a.get(1) - b.get(1);
            });

            // Add rowWise sorted values for current column
            List<Integer> currCol = new ArrayList<>();
            for(int i=0 ; i<map.get(col).size() ; i++){
                currCol.add(map.get(col).get(i).get(1));
            }

            res.add(currCol);
        }

        return res;
    }
}