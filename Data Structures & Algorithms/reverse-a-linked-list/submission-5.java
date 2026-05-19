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
		int count = 0;
		while (head != null) {
			if (count == 0) {
				result = new ListNode(head.val);
				count++;
			}
            if (head.next == null) {
				return result;
			}
			head = head.next;
			int nextVal = head.val;
			result = new ListNode(nextVal, result);

		}
    return result;
    }
 
}
