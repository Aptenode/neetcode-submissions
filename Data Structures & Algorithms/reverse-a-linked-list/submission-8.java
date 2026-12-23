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

I'm gonna use the same list, but reverse the next value. And so i'm gonna recycle the elements.

time: O(n), where n is the number of node of our linked list. I'm gonna run through all of them.
space: O(1), i'm gonna recycling the current element, i'm gonna just changing the order of the nodes.
*/


/*

0 -> 1 -> 2 -> 3 -> null
                    ^
3 -> 2 -> 1 -> 0 -> null

tmp=null
previous=3


*/

public ListNode reverseList(ListNode head) {
	ListNode previous = null;
	while(head != null) {
		ListNode tmp = head.next;
		head.next = previous;
		previous = head;
		head = tmp;
	}

	return previous;
}
}
