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
	
	ListNode slowPointer = head;
	ListNode fastPointer = head;
	ListNode previous = null;
	int counter = 0;

	//() -> 1 -> 2 -> 3 -> 4 -> null
	//() -> 1 -> 2 -> null
	//() -> 1 -> null
	//d     s    f
	// count = 2 // n = 2
	while (fastPointer != null) {
		if (counter >= n) {
			previous = slowPointer;
			slowPointer = slowPointer.next;	
		}
		fastPointer = fastPointer.next;
		counter++;
	}

	if (previous != null) {
		previous.next = slowPointer.next;
	} else {
		head = head.next;
	}

	return head;

}


}
 