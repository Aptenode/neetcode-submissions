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

() -> 5 -> N
 s    f
() -> 1 -> 2 -> N
 s         f  


() -> 1 -> 2 -> 3 -> 4 -> N, n = 2
() -> 5 -> N n=1
() -> 1 -> 2 -> N n=2
s          f
d

*/

public ListNode removeNthFromEnd(ListNode head, int n) {
	ListNode dummy = new ListNode(0, head);

	ListNode fast = dummy;
	ListNode slow = dummy;
	
	for(int i = 0; i < n; i++) {
		fast = fast.next;
	}

	while(fast != null && fast.next != null) {
		slow = slow.next;
		fast = fast.next;
	}

	slow.next = slow.next.next;

	return dummy.next;
}
}
