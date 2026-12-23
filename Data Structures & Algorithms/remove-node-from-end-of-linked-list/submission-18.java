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

public ListNode removeNthFromEnd(ListNode head, int n) {
	ListNode dummy = new ListNode(0, head);
	ListNode slow = dummy;
	ListNode fast = dummy;
	
	//() -> 1 -> 2 -> 3 -> 4 -> null // n=2
	//s          f


	for (int i = 0; i < n; i++) {
		fast = fast.next;
	}
	
	
	//() -> 1 -> 2 -> 3 -> 4 -> null // n=2
	//           s         f
	while(fast != null && fast.next != null) {
		fast = fast.next;
		slow = slow.next;
	}
	//() -> 1 -> 2 -> 4 -> null // n=2
	//           s         f
	slow.next = slow.next.next;
	
	//1 -> 2 -> 4 -> null // n=2
	return dummy.next;
}

}
 