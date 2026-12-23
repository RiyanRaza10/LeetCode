/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public int numComponents(ListNode head, int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int val : nums) set.add(val);

        ListNode temp = head;
        int curr = 0 , total = 0;

        while(temp != null){
            if(set.contains(temp.val)){
                curr++;
            }
            else {
                if(curr != 0) total++;
                curr = 0;
            }

            temp = temp.next;
        }

        if(curr != 0) total++;

        return total;
    }
}