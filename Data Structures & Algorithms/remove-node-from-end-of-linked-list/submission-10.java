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
    
	ListNode firstPointer = head;
	ListNode secondPointer = head;
	ListNode previousNode = null;


	//1 -> 2 -> 3 -> 4 -> null // n = 2
	//          s         f
	//counter=4 // prev = 2 ->
	int counter = 0;
	while(firstPointer != null) {
		if (counter >= n) {
			previousNode = secondPointer;
			secondPointer = secondPointer.next;
		}
		
		firstPointer = firstPointer.next;
		counter++;
	}

	if (previousNode == null) {
		head = head.next;
	} else {
		previousNode.next = secondPointer.next;
	}

	return head;
}

}
 