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
	ListNode speed = dummy;

	//() -> 2  -> null //2
	//l          r
	//() -> 
	for(int i = 0; i < n; i++) {
		speed = speed.next;
	}


	while(speed.next != null) {
		speed = speed.next;
		slow = slow.next;
	}

	slow.next = slow.next.next;

	return dummy.next;
}


}
 