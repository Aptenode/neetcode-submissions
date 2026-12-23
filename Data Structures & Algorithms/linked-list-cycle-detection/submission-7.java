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
//time: O(n) where n is the number of node of the list
//space: O(1) we don't use any complexe variable, we recycle the input


//1 -> 2 -> 3 -> 4 -> 2 -> …
//               fs    

public boolean hasCycle(ListNode head) {
	ListNode slow = head;
	ListNode fast = head;


	while(fast != null && fast.next != null) {
		slow = slow.next;
		fast = fast.next.next;

		if (slow == fast) {
			return true;
		}
	}


	return false;
}
}
