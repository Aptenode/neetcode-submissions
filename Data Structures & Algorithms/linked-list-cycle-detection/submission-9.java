class Solution {


/*
I'm thinking of using a slow and a fast pointer, if the fast pointer catch the first, we have a cycle.

time: O(n), i'm running through all nodes at least one time, so n is the length of the linked list.
space: O(1), i'm juste using the existing element, i Don't need extra memory.

*/



/*
1,2 -> X
1,2,3,4 -> Y
1 -> X
[] -> X


1 -> 2 -> 3 - > 4 -> ...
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


