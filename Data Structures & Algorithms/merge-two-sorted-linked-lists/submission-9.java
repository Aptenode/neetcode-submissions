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

//time: O(n + m) where n is the length of the list1 and m is the length of list2
//space: O(1) where recycling the linked, so there no more usage space usage.

public ListNode mergeTwoLists(ListNode l1, ListNode l2) {
	ListNode start = new ListNode();
	ListNode dummy = start;	

	while(l1 != null && l2 != null) {
		int val1 = l1.val;
		int val2 = l2.val;

		if (val1 <= val2) {
			dummy.next = l1;
			l1 = l1.next;	
		} else {
			dummy.next = l2;
			l2 = l2.next;
		}
	
		dummy = dummy.next;
	}

	if (l1 != null) {
		dummy.next = l1;
	} else if (l2 != null) {
		dummy.next = l2;
	}

	return start.next;
}
}