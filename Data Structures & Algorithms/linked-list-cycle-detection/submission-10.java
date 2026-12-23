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
time: O(n)
space: O(1)


 1 -> 2 -> 3 -> 4 -> null
                fs           


*/

public boolean hasCycle(ListNode head) {

	ListNode slow = head;
	ListNode fast = head;

 	while(fast != null && fast.next != null) {
		slow = slow.next;
		fast = fast.next.next;

		if(slow == fast) {
			return true;
		}
	}

	return false;
}
}
