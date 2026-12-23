class Solution {

/*

I'm thinking split the challenge in 3 parts.
Fist split the list in two chuncks.
reverse the second list 
And merge both together.

By doing that we are going to have the Following complexity

time:

O(n) we are first going to run through all node once so O(n). We are going to run through half element to reverse list2 so O(n/2) at the end we run through both list to merge them so O(n) again. We can simplify by O(n).

space: O(1) we recycling the input so it's fix.


*/


/*
 2 -> 4 -> 6 -> 8 -> 10 -> null
 s     f


l1=2 -> 4 -> 6 -> null
l2=10 -> 8 -> null


*/

public void reorderList(ListNode head) {
	ListNode list1 = head;
	ListNode list2 = this.splitList(list1);

	list2 = this.reverseList(list2);
	

	this.mergeListes(list1, list2);
}


/*
l1=2 -> 4 -> 6 -> null
             ^
l2=10 -> 8 -> null
              ^

tmp1=6 -> null

tmp2=8 -> null


*/

private void mergeListes(ListNode list1, ListNode list2) {

	while(list1 != null && list2 != null) {
		ListNode tmp1 = list1.next;
		ListNode tmp2 = list2.next;

		list1.next = list2;
		list2.next = tmp1;


		list1 = tmp1;
		list2 = tmp2;
	}	
}

/*

8 -> 10 -> null
           ^

10 -> 8 -> null

tmp= null
pre=10 -> 8 -> null




*/

private ListNode reverseList(ListNode head) {

	ListNode previous = null;


	while(head != null) {
		ListNode tmp = head.next;
		head.next = previous;
		previous = head;
		head = tmp;
	}

	return previous;
}



/*
 () -> 2 -> 4 -> 6 -> 8 -> 10 -> null
 s     f




*/

private ListNode splitList(ListNode head) {
	ListNode start = new ListNode(0, head);
	
	ListNode slow = start;
	ListNode fast = start;	


	while(fast != null && fast.next != null) {
		fast = fast.next.next;
		slow = slow.next;
	}
	ListNode list2 = slow.next;

	slow.next = null;

	return list2;
} 

}








