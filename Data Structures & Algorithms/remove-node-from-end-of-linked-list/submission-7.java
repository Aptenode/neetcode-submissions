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
	ListNode start = head;
	ListNode firstPointer = head;
	ListNode previousToSecondPointer = null;
	ListNode secondPointer = head;
	//1  2  3  4 -> null // n = 1
	//         ^  ^
	//counter=4//previous=3  4 
	int counter = 0;
	while(firstPointer != null) {
		if (counter >= n) {
			previousToSecondPointer = secondPointer;
			secondPointer = secondPointer.next;	
		}
		firstPointer = firstPointer.next;
		counter++;
	}
    if (previousToSecondPointer != null) {
        previousToSecondPointer.next = secondPointer.next;
    } else {
        return start.next;
    }
	

	return start;
}
}
 