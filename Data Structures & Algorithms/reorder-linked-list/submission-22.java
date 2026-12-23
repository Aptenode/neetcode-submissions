class Solution {
public void reorderList(ListNode head) {
	ListNode slow = head;
	ListNode fast = head.next;


	//0 -> 1 -> 2 -> 3 -> 4 -> 5 -> 6 -> null
	//               s                   f 
	while(fast != null && fast.next != null) {
		slow = slow.next;
		fast = fast.next.next; 	
	}

	ListNode list2 = slow.next;
	slow.next = null;

	//0 -> 1 -> 2 -> 3 -> null
	//4 -> 5 -> 6 -> null
	
	ListNode reversedList2 = this.reverseLinkedList(list2);

	
	//0 -> 1 -> 2 -> 3 -> null
	//6 -> 5 -> 4 -> null
	

	this.mergeLinkedLists(head, reversedList2);

}


private ListNode reverseLinkedList(ListNode head) {

	ListNode previous = null;
	//4 -> 5 -> 6 -> null
	//          ^
	//previous=5 ->  //tmp= null
	//6 -> 5 -> 4 -> null
	while(head != null) {
		ListNode tmp = head.next;
		head.next = previous;
		previous = head;
		head = tmp;
	}

	return previous;
}

private void mergeLinkedLists(ListNode l1, ListNode l2) {
	//0 -> 1 -> 2 -> 3 -> null
	//          ^
	//6 -> 5 -> 4 -> null
	//          ^
	//0 -> 6 -> 1 -> 5 -> 2 -> 4 -> 3 -> null
	//tmp1=3 -> //tmp2=null
	while(l2 != null) {
		ListNode tmp1 = l1.next;
		ListNode tmp2 = l2.next;

		l1.next = l2;
		l2.next = tmp1;


		l1 = tmp1;
		l2 = tmp2;
	}

}

}