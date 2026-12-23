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
    if (head.next == null) {
        return;
    }

	// 1 -> null
    // b
	ListNode beginingOfFirstList = head;
	ListNode beginingOfSecondList = this.splitLinkedList(head);
	
	
	ListNode beginingOfReversedSecondList = this.reverseLinkedList(beginingOfSecondList);

	
	this.mergeLinkedList(beginingOfFirstList, beginingOfReversedSecondList);
}

private ListNode splitLinkedList(ListNode head) {

	ListNode fastPointer = head;
	ListNode slowPointer = head;
	ListNode previousPointer = null;

	// 0 -> 1 -> 2 -> 3 -> 4 -> 5 -> 6 -> null
	//                s              f 

	while (fastPointer != null && fastPointer.next != null) {
		fastPointer = fastPointer.next.next;
		previousPointer = slowPointer;
		slowPointer = slowPointer.next;
	}

	if (previousPointer != null) {
		previousPointer.next = null;
	}

	return slowPointer;

}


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


private void mergeLinkedList(ListNode list1, ListNode list2) {


	int counter = 0;
	while(list1 != null && list2 != null) {
		if (counter % 2 > 0) {
			ListNode tmp = list2.next;
			list2.next = list1;
			list2 = tmp;
		} else {
			ListNode tmp = list1.next;
			list1.next = list2;
			list1 = tmp;
		}
		counter++;		
	}
}



}
