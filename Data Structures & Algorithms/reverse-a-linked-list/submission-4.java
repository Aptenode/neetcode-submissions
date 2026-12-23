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
	if (head == null) {
		return null;
	}

	//0 -> 1 -> 2 -> 3
	//null <- 0 <- 1 <- 2 <- 3
	//tmp  null
	// previous 3

	ListNode previousNode = null;
	
	while(head != null) {
		ListNode tmp = head.next;
		head.next = previousNode;
		previousNode = head;
		head = tmp;
	}


	return previousNode;
}
}
