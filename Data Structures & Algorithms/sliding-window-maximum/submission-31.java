class Solution {
public int[] maxSlidingWindow(int[] nums, int k) {

	Deque<Integer> deque = new ArrayDeque<>();
	int[] result = new int[nums.length - k + 1];
	
	//1  2  1  0  4  2  6
	//         L     R
	//4
	//0  1  2  3  4  5  6
	//2 2 4 5 6
	int left = 0;
	for(int right = 0; right < nums.length; right++) {
		int currentValue = nums[right];
		while(!deque.isEmpty() && nums[deque.getLast()] < currentValue) {
			deque.removeLast();
		}
		deque.addLast(right);

		if (left > deque.getFirst()) {
			deque.removeFirst();
		}

		if (right - left + 1 >= k) {
			result[left] = nums[deque.getFirst()];
			left++;
		}
		
	}
	return result;
} 
}
           