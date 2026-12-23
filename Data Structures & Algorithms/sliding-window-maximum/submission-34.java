class Solution {
public int[] maxSlidingWindow(int[] nums, int k) {

	Deque<Integer> deck = new ArrayDeque<>();
	int[] result = new int[nums.length - k + 1];


	//1  2  1  0  4  2  6 // k = 3
	//      L     R
	//0  1  2  3  4  5  6
    // /deck/4
    //  /res/[2,2,0,0,0]

	int left = 0;
	for(int right = 0; right < nums.length; right++) {
		int currentNum = nums[right];
		while(!deck.isEmpty() && currentNum > nums[deck.getLast()]) {
			deck.removeLast();
		}

		deck.addLast(right);

		if (left > deck.getFirst()) {
			deck.removeFirst();
		}		

		if (right - left + 1 >= k) {
			result[left] = nums[deck.getFirst()];
			left++;
		}
        
	}

	return result;
} 

}

           