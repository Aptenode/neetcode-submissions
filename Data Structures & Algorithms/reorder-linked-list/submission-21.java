class Solution {
public void reorderList(ListNode head) {
	ListNode slow = head;
	ListNode fast = head.next;
	// 0 -> 1 -> 2 -> 3 -> null
	// 4 -> 5 -> 6 -> null

	while(fast != null && fast.next != null) {
		slow = slow.next;
		fast = fast.next.next;
	}
	
	ListNode list2 = slow.next;
	slow.next = null;

	// 0 -> 1 -> 2 -> 3 -> null
	// 4 -> 5 -> 6 -> null

	
	ListNode list2Reversed = this.reverseLinkedList(list2);

	// 0 -> 1 -> 2 -> 3 -> null
	// 6 -> 5 -> 4 -> null
	
	this.mergeLinkedLists(head, list2Reversed);
	// 0 ->  6 -> 1 -> 5 -> 2 -> 4 -> 3 -> null
}


private ListNode reverseLinkedList(ListNode head) {

	// 4 -> 5 -> 6 -> null
	//                 i
	// 6 -> 5 -> 4 -> null
	// previous = 6 -> // tmp=null
	ListNode previous = null;
	
	while(head != null) {
		ListNode tmp = head.next;
		head.next = previous;
		previous = head;
		head = tmp;
	}

	return previous;
}



private void mergeLinkedLists(ListNode list1, ListNode list2) {

	// 0 -> 1 -> 2 -> 3 -> null
	//                i
	// 6 -> 5 -> 4 -> null
	//               i
	// 0 ->  6 -> 1 -> 5 -> 2 -> 4 -> 3 -> null
	//tmp1= 3 ->//tmp2=null
	while(list2 != null) {
		ListNode tmp1 = list1.next;
		ListNode tmp2 = list2.next;

		list1.next = list2;
		list2.next = tmp1;

		list1 = tmp1;
		list2 = tmp2;
	}	

}
}