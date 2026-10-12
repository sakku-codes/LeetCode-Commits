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
    public ListNode deleteDuplicates(ListNode head) {
        ListNode curr = head;

        ListNode prev = curr;
        if(curr == null){
            return curr;
        }
        while(curr != null){
            if(curr.val == prev.val){
                curr = curr.next;
            }
            else{
                prev.next = curr;
                prev = curr;
            }
        }
        prev.next = null;
        return head;
    }
}
