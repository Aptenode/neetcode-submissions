class Solution {
public int[] maxSlidingWindow(int[] nums, int k) {
	if (k > nums.length) {
		throw new IllegalArgumentException("These inputs are incorrect.");
	}

	Deque<Integer> deque = new ArrayDeque<>();
	int[] result = new int[nums.length - k + 1];
	// 1  2  1  0  4  2  6 // k = 3
	//       L     R
	// 4
	// 4
	// res = 2,2,0,0,0,
	int left = 0;
	for (int right = 0; right < nums.length; right++) {
		int currentElement = nums[right];
		while(!deque.isEmpty() && currentElement >= nums[deque.getLast()]) {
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
           