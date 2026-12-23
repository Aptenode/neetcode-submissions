class Solution {
public void reorderList(ListNode head) {
	if (head == null || head.next == null) {
		return;
	}

	//0 -> 1 -> 2 -> 3 -> 4 -> 5 -> 6 -> null
	//sf
	
	ListNode list2 = this.splitLinkedList(head);
	
	//0 -> 1 -> 2 -> 3 -> null
	//4 -> 5 -> 6 -> null	

	ListNode list2Reversed = this.reversedLinkedList(list2);

	//0 -> 1 -> 2 -> 3 -> null
	//6 -> 5 -> 4 -> null	

	this.mergeLinkedListes(head, list2Reversed);
}

private ListNode splitLinkedList(ListNode head) {
	ListNode slow = head;
	ListNode fast = head.next;

	//0 -> 1 -> 2 -> 3 -> 4 -> 5 -> 6 -> null
	//               s                   f
	//0 -> 1 -> 2 -> 3 -> null
	//4 -> 5 -> 6 -> null
	while(fast != null && fast.next != null) {
		slow = slow.next;
		fast = fast.next.next;
	}

	ListNode list2 = slow.next;
	slow.next = null;

	return list2;
}


private ListNode reversedLinkedList(ListNode head) {
	//4 -> 5 -> 6 -> null
	//          ^	
	//previous= 6 ->  // tmp =  null
	//6 -> 5 -> 4 -> null
	ListNode previous = null;

	while (head != null) {
		ListNode tmp = head.next;
		head.next = previous;
		previous = head;
		head = tmp;
	} 
	return previous;
}


private void mergeLinkedListes(ListNode list1, ListNode list2) {

	//0 -> 1 -> 2 -> 3 -> null
	//          ^
	//6 -> 5 -> 4 -> null
	//          ^
	// tmp1 = 3 ->  //tmp2 =  null
	//0 -> 6 -> 1 -> 5 -> 2 -> 4 -> 3 -> null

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