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
public void reorderList(ListNode head) {
    ListNode result = head;
	ListNode firstStart = head;
	ListNode secondStart = head;
	ListNode tmp = head;

	//0 -> 1 -> 2 -> 3 -> null  // 4 -> 5 -> 6 -> null
	//               ^             
	//

	int count = 0;
	while (tmp != null && tmp.next != null) {
		secondStart = secondStart.next;
		tmp = tmp.next.next;
	}	

	ListNode tmp2 = secondStart.next;
	secondStart.next = null;

	//0 -> 1 -> 2 -> 3 -> null  // 4 -> 5 -> 6 -> null
	//firstStart//0 -> 1 -> 2 -> 3 -> null  
	//secondStart// 4 -> 5 -> 6 -> null
	secondStart = this.reverseList(tmp2);
	//firstStart//0 -> 1 -> 2 -> 3 -> null
	//secondStart// 6 -> 5 -> 4 -> null
	
	head = this.mergeListes(firstStart, secondStart);
}

private ListNode reverseList(ListNode head) {
	ListNode previousNode = null;	
	
	//secondStart// 4 -> 5 -> 6 -> null
		//      ^

	while(head != null) {
		ListNode tmp = 	head.next;
		head.next = previousNode;
		previousNode = head;
		head = tmp;
	}
	//secondStart// 6 -> 5 -> 4 -> null
	return previousNode;
}


private ListNode mergeListes(ListNode list1, ListNode list2) {
	ListNode start = new ListNode();

	ListNode dummyNode = start;
	
	int counter = 0;

	//firstStart//  0 -> 1 -> 2 -> 3 -> null
	//		               ^
	//secondStart// 6 -> 5 -> 4 -> null
	//		                ^

	//dummy// () -> 0 -> 6 ->  1 -> 5 -> 2 -> 4 -> 3 -> null
		// s                              ^
	while(list1 != null && list2 != null) {
		if (counter % 2 == 0) {
			dummyNode.next = list1;
			list1 = list1.next;
		} else {
			dummyNode.next = list2;
			list2 = list2.next;
		}
		dummyNode = dummyNode.next;
		counter++;
	}
	
	if (list1 != null) {
		dummyNode.next = list1;	
	} else if (list2 != null) {
		dummyNode.next = list2;	
	}
	
	return start.next;	
}

}
