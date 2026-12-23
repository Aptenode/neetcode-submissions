class Solution {

/*

I'm thinking of using two pointers, i need to persist the max value of the window, to do that i'm thinking of using a Deque. So i get the value behind the right pointer, and i try to remove all deque element from the last, if those are inferior to my current value. And so by doing that each lap i juste need to get the first element of our deque to get the max of the window.

I'm going to have a main loop, i'm going to have another loop to update the deque and be sure we got at first position Always the highest value of the window.

time: O(n) where n is the length of the input, in facte we are going with pointer to run once through the input.
space: O(n) in worst case we can store all the input in the deque.


    1  2  1  0  4  2  6
          L     R
    0  1  2  3  4  5  6

deque=[[4, 4]]
res=[2,2,4]

*/

private final static int VALUE = 0;
private final static int INDEX = 1;

public int[] maxSlidingWindow(int[] nums, int k) {
	int[] result = new int[nums.length - k + 1];

	Deque<int[]> deque = new ArrayDeque<>();
	
	int left = 0;
	for(int right =0; right < nums.length; right++) {
		
		while(!deque.isEmpty() && deque.getLast()[VALUE] < nums[right]) {
			deque.removeLast();
		}
		deque.addLast(new int[] {nums[right], right});
		if(right - left + 1 >= k) {
			int[] current = deque.getFirst();
			result[left] = current[VALUE];
			if(current[INDEX] == left) {
				deque.removeFirst();	
			}
			left++;
		}
		
		
	}
	return result;
}
}