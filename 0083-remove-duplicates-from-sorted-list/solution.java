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
        ListNode prev = head;
        if(head == null){
            return head;
        }
        ListNode next = prev.next;
        prev.next = null;
        while(next != null){
            if(prev.val == next.val){
                next = next.next;
                continue;
            }
            else{
                prev.next = next;
                prev = next;
                next = prev.next;
                prev.next = null;
            }
        }
        return head;
    }
}
