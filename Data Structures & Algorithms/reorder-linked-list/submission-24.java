class Solution {



public void reorderList(ListNode head) {
	ListNode list1 = head;

	ListNode slow = head;
	ListNode fast = head;

	//1 ->2 -> 3 ->  4 -> 5 -> 6 -> null
	//               s              f
	while(fast != null && fast.next != null) {
		fast = fast.next.next;
		slow = slow.next;
	}

	ListNode list2 = slow.next;
	slow.next = null;
	ListNode reversedList2 = this.reverseLinkedList(list2);
	
	
	this.mergeLinkedLists(list1, reversedList2);

}

//1 -> 2 -> 3 -> null
//              ^
//6 -> 5 -> 4 -> null
//              ^
//tmp1= null ->//tmp2=null 
//1 ->6 -> 2 ->  5 -> 3 -> 4 -> null
private void mergeLinkedLists(ListNode l1, ListNode l2) {
	while(l2 != null) {
		ListNode tmp1 = l1.next;
		ListNode tmp2 = l2.next;

		l1.next = l2;
		l2.next = tmp1;

		l1 = tmp1;
		l2 = tmp2;		
	}
} 

//1 -> 2 -> 3 -> null
//               ^
//3 -> 2 -> 1 -> null
//previous=3 ->//tmp=null
private ListNode reverseLinkedList(ListNode head) {

	ListNode previous = null;

	while(head != null) {
		ListNode tmp = head.next;
		head.next = previous;
		previous = head;
		head = tmp;
	}

	return previous;
}
}