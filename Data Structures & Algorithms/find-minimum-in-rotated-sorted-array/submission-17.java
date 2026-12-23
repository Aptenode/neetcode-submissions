public class Solution {

//time: O(logn) where n is the size of the nums input.
//space: O(1) using only primitive basic value.

public int findMin(int[] nums) {
	if (nums.length < 2) {
		return nums[0];
	}


	int left = 0;
	int right = nums.length - 1;
	int mid = 0;

	//3  4  5  6  1  2
	//      M  L     R  
	//0  1  2  3  4  5
	while(left < right) {
		mid = (right - left) / 2 + left;
		if (nums[mid] < nums[right]) {
			right = mid;
		} else {
			left = mid + 1;	
		}
	}
	
	return nums[left];
}
}