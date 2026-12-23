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
public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
	ListNode start = new ListNode();
	ListNode dummy = start;
	//      1 -> 2 -> 4 -> null 
	//                      ^
	//      1 -> 3 -> 5 -> null
	//                ^
	//() -> 1 -> 1 -> 2 -> 3 -> 4 -> 5 -> null
	//       s                         ^

	while(list1 != null && list2 != null) {
		int val1 = list1.val;
		int val2 = list2.val;

		if (val1 <= val2) {
			dummy.next = list1;
			list1 = list1.next;	
		} else {
			dummy.next = list2;
			list2 = list2.next;
		}
		dummy = dummy.next;
	}


	if (list1 != null) {
		dummy.next = list1;
	} else if (list2 != null) {
		dummy.next = list2;
	}

	return start.next;
}
}