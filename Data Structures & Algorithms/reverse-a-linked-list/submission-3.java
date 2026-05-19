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
    public ListNode reverseList(ListNode head) {
          ListNode result = null;
        while(head != null){
            result = new ListNode(head.val,result);
            if(head.next == null){
            return result;
            }
            head = head.next;
        }
        return result;
    }
}
