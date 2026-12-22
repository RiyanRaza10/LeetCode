/*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node next;

    public Node() {}
    
    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _next) {
        val = _val;
        left = _left;
        right = _right;
        next = _next;
    }
};
*/

class Solution {
    public Node connect(Node root) {
        if(root == null) return root;

        Queue<Node> q = new ArrayDeque<>();
        q.offer(root);

        while(!q.isEmpty()){
            int currLvlSize = q.size();
            List<Node> currLvl = new ArrayList<>();

            for(int i=0 ; i<currLvlSize ; i++){
                Node curr = q.poll();

                if(curr.left != null){
                    q.offer(curr.left);
                    currLvl.add(curr.left);
                }
                if(curr.right != null){
                    q.offer(curr.right);
                    currLvl.add(curr.right);
                }
            }

            // Point each node to next on current level
            for(int i=0 ; i<currLvl.size()-1 ; i++){
                currLvl.get(i).next = currLvl.get(i+1);
            }
        }

        return root;
    }
}