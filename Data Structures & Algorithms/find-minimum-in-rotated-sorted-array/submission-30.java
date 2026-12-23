class Solution {

/*     
    time: O(log n)
    space: O(1)

4,5,6,7
LR
0 1 2 3 4 5



*/

public int findMin(int[] nums) {
	
	int left = 0;
	int right = nums.length - 1;

	while(left < right) {
		int mid = (right - left) / 2 + left;

		if(nums[mid] < nums[right]) {
			right = mid;
		} else {
			left = mid + 1;
		}
	}

	return nums[left];    
}
}
