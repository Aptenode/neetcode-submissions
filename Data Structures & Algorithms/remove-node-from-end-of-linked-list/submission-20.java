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

I'm thinking of recycling the current element, and so use two pointers, one fast and one slow.
We are going to make run the fast pointer with a first loop until i < n.

With a second loop we are going to make move the two pointers at the same speed, and when the fast is going to reach the end or is null we are going to make point the slow pointer on the next of next element.

time: O(n) where n is the number of node of the linkedlist
space: O(1) we are recycling the current linked list so we Don't need any additionnal variable.


*/

/*

() -> 2 -> null   , n = 2

^s         f

i = 

*/


public ListNode removeNthFromEnd(ListNode head, int n) {
	
	ListNode start = new ListNode(0, head);

	ListNode fast = start;
	ListNode slow = start;
	
	for(int i = 0; i < n; i++) {
		fast = fast.next;
	}


	while(fast != null && fast.next != null) {
		fast = fast.next;
		slow = slow.next;
	}

	
	slow.next = slow.next.next;

	return start.next;
}
}
