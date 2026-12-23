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

	//0 -> 1 -> 2 -> 3 -> null
	//                    s 
	// 3 -> 2 -> 1 -> 0 -> null
	// previous= 3 ->  , temp= null


	ListNode previous = null;
	
	while(head != null) {
		ListNode temporary = head.next;
		head.next = previous;
		previous = head;
		head = temporary;
	}
    	return previous;
}

}
