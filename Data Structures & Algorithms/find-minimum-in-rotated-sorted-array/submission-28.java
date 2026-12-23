class Solution {


/*

     3  4  5  6  1  2 

     6  1  2  3  4  5 	
        LR                 

     0  1  2  3  4  5


time:O(log n)
space: O(1)


*/


public int findMin(int[] nums) {
	int left = 0;
	int right = nums.length - 1;
	

	while(left < right) {
		int mid = (right - left) / 2  + left;
		
		if(nums[mid] > nums[right]) {
			left = mid + 1;
		} else {
			right = mid;
		}
	}

	return nums[left];
}
}
