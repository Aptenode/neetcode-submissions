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
public boolean hasCycle(ListNode head) {
	
	ListNode firstPointer = head;
	ListNode secondPointer = head;	

	while(firstPointer != null && firstPointer.next != null) {
		secondPointer = secondPointer.next;
		firstPointer = firstPointer.next.next;
		if (secondPointer == firstPointer) {
			return true;
		}
	}

	return false;
}
}
