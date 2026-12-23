class Solution {

/*
I'm thinking of using a dummy node at the begining.
With a main loop, i'm gonna run throught both until one of them are null.
each time i'm going to get the first value of it and compare to each other. If the smallest is comming a make pointing my dummy node to it and move the begining of the list to it.

At the end if any left over exist from one list or the other i'm gonna point the last node to it.

I need to save the start point to not loosing the begining.


time: O(n + m) where n is the length of the first list and m the length of the second. We are going to run through each value once.

space: O(1) We are recycling the input so it's cost Nothing in space.


*/



/*

list1 = 1 -> 2 -> 4 -> null 
                       ^      
list2 = 1 -> 3 -> 5 -> null
                  ^

() -> 1 -> 1 -> 2 -> 3 -> 4 ->  5 -> null

  
s                         d

*/

public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
	ListNode start = new ListNode();
	
	ListNode dummy = start;


	while(list1 != null && list2 != null) {
		int val1 = list1.val;
		int val2 = list2.val;
		
		if(val1 <= val2) {
			dummy.next = list1;
			list1 = list1.next;
		} else {
			dummy.next = list2;
			list2 = list2.next;
		}
		dummy = dummy.next;
	}

	if(list1 != null) {
		dummy.next = list1;	
	} else if(list2 != null) {
		dummy.next = list2;
	}

	return start.next;	
}
}











