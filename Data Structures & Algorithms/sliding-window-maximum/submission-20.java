class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
	if (k > nums.length) {
		throw new IllegalArgumentException("the inputs are incorrect !");
	}
	
	Deque<Integer> queue = new ArrayDeque<>();
	int[] result = new int[nums.length - k + 1];
	

	//1 2 1 0 4 2 6  k = 3
	//  L     R
//      val//4
//    index//1 2 3
//   result//2
	int left = 0;
	for(int right = 0; right < nums.length; right++) {
		while(!queue.isEmpty() && nums[queue.getLast()] < nums[right]) {
			queue.removeLast();
		}
		queue.addLast(right);

		if (left > queue.getFirst()) {
			queue.removeFirst();
		}

		if (right + 1 >= k) {
			result[left++] = nums[queue.getFirst()];
		}
		
	}
	return result;
    }    	
}
           