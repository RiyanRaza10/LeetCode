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
class FindElements {
    TreeNode globalRoot;
    HashSet<Integer> set = new HashSet<>();

    void dfs(TreeNode root){
        if(root == null) return;

        int x = root.val;
        set.add(root.val);
        if(root.left != null){
            root.left.val = 2*x + 1;
            dfs(root.left);
        }
        if(root.right != null){
            root.right.val = 2*x + 2;
            dfs(root.right);
        }
    }

    public FindElements(TreeNode root) {
        globalRoot = root;
        root.val = 0;
        dfs(root);
    }
    
    public boolean find(int target) {
        return set.contains(target);
    }

    // boolean findDfs(TreeNode root , int target){
    //     if(root == null) return false;

    //     if(root.val == target) return true;
    //     boolean left = findDfs(root.left , target);
    //     boolean right = findDfs(root.right , target);

    //     if(left || right) return true;
    //     if(!left && !right) return false;

    //     return true;
    // }
}

/**
 * Your FindElements object will be instantiated and called as such:
 * FindElements obj = new FindElements(root);
 * boolean param_1 = obj.find(target);
 */