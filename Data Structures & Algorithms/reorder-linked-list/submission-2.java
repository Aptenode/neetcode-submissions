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
	
	ListNode startFirst = head;
	ListNode middle = head;
	ListNode fastPointer = head;
	
	//0 -> 1 -> 2 -> 3 -> 4 -> 5 -> 6 -> null
	//               s              f
	while (fastPointer != null && fastPointer.next != null) {
		middle = middle.next;
		fastPointer = fastPointer.next.next;
	}

	ListNode startSecond = middle.next;
    middle.next = null;
	// 4 -> 5;
	
	ListNode reversedSecondList =  this.reverseSecondeList(startSecond);
	// 6 -> 5 -> 4 -> null
	
	
	head = mergeList(startFirst, reversedSecondList);
	
}

private ListNode reverseSecondeList(ListNode startSecond) {
	//4 -> 5 -> 6 -> null //tmp = null
	//^
	//null <- 4 <- 5 <- 6 
	ListNode previousNode = null;

	while (startSecond != null) {
		ListNode tmp = startSecond.next;
		startSecond.next = previousNode;
		previousNode = startSecond;
		startSecond = tmp;
	}
	// 6 -> 5 -> 4 -> null
	return previousNode;
}

private ListNode mergeList(ListNode first, ListNode second) {
	ListNode result = first;
	int counter = 0;
	//6 -> 5 -> 4 -> null
	//               ^	
	//0 -> 1 -> 2 -> 3 -> 4 -> 5 -> 6 -> null
	//                    s              
	//               ^
	//0-> 6 -> 1 -> 5 -> 2 -> 4 -> 3 -> 4
	while (first != null && second != null) {
		if (counter % 2 > 0) {
			ListNode tmp = second.next;
			second.next = first;
			second = tmp;
		} else {
			ListNode tmp = first.next;
			first.next = second;
			first = tmp;
		}
		counter++;

	}

	return result;
}
}
