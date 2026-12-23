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
//time : O(n) n is the length of the linked list, or the nb of node of my list as you wish
//space: O(1) because i'm not using any extra memory

public ListNode reverseList(ListNode head) {	

//0 -> 1 -> 2 -> 3 -> null // previous=
//                    ^
//3 -> 2 -> 1 -> 0 -> null
//previous = 3 -> // tmp = null

	ListNode previous = null;
	while (head != null) {
		ListNode tmp = head.next;
		head.next = previous;
		previous = head;
		head = tmp;
	} 

	return previous;
}

}
