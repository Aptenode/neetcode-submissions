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

/*

time : O(n)
space: O(1)


0 -> 1 -> 2 -> 3 -> null
                    ^
null <- 0 <- 1 <- 2 <- 3

prev=3
next=null




*/

public ListNode reverseList(ListNode head) {

	ListNode previous = null;

	while(head != null) {
		ListNode next = head.next;
		head.next = previous;
		previous = head;
		head = next;
	}

	return previous;
}
}









