class Solution {
public int rob(int[] nums) {
	if(nums.length == 1) {
		return nums[0];
	} else if(nums.length == 2) {
		return Math.max(nums[0], nums[1]);
	}

	int rob1 = this.robNeighborhood(0, nums.length - 2, nums);
	int rob2 = this.robNeighborhood(1, nums.length - 1, nums);

	return Math.max(rob1, rob2);
}


/*

3  4  3

0  1  2

start = 0
end = 2

*/

private int robNeighborhood(int start, int end, int[] nums) {
	if(end - start + 1 == 2) {
		return Math.max(nums[start], nums[start + 1]);
	}

	int nMinus2 = nums[start];
	int nMinus1 = Math.max(nums[start], nums[start + 1]);
	int current = nMinus1;

	for(int i = start + 2; i <= end; i++) {
		current = Math.max(nMinus1, nMinus2 + nums[i]);
		nMinus2 = nMinus1;
		nMinus1= current;
	}

	return current;
}


}
