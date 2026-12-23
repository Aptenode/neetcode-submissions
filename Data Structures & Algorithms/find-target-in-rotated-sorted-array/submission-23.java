class Solution {

/*

time: O(log n)
space: O(1)

      

      3  5  6  0  1  2 target = 2

                     LMR
      0  1  2  3  4  5


*/

public int search(int[] nums, int target) {
    
	int left = 0;
	int right = nums.length - 1;

	while(left <= right) {
		int mid = (right - left) / 2 + left; 
		if(nums[mid] == target) {
			return mid;
		} else if(nums[left] <= nums[mid]) {
			if(target >= nums[left] && target <= nums[mid]) {
				right = mid;
			} else {
				left = mid + 1;
			}
		} else {
			if(target >= nums[mid] && target <= nums[right]) {
				left = mid;
			} else {
				right = mid - 1;
			}
		}
	}

	return -1;

}
}
