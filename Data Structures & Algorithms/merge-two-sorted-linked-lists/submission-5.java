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
	ListNode tmp = start; 
	//list1 = 1 -> 2 -> 4 -> null // list2 = 1 -> 3 -> 5 -> null
	//                        ^                        ^ 
	//tmp= () -> 1 -> 1 -> 2 -> 3 -> 4 -> 5 -> null
	//      s                        ^


	while (list1 != null && list2 != null) {
		int valL1 = list1.val;
		int valL2 = list2.val;

		if (valL1 <= valL2) {
			tmp.next = list1;
			list1 = list1.next;
		} else {
			tmp.next = list2;
			list2 = list2.next;
		}
		tmp = tmp.next;
	}

	if (list1 != null) {
		tmp.next = list1;
	} else if (list2 != null) {
		tmp.next = list2;
	}

	return start.next;
}
}