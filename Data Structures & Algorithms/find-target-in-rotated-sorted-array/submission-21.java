class Solution {

/*
I'm thinking off using dichotomique reasearch. And so to do that i'm going to use three pointer and each iteration, i'm gonna evaluate if i have to take the range of left or of right and set my pointer again and again.

3  4  5  6  1  2
3  5  6  0  1  2

6  1  2  3  4  5 t=1
L     M        R
0  1  2  3  4  5 

O(logn) where n is the number of element and with dichotomique research we are going to avoid running through each value.
O(1) we are going to use only primitive values.
*/

/*
3  4  5  6  1  2


3  5  6  0  1  2 t=1
         L     R   
0  1  2  3  4  5 


*/

public int search(int[] nums, int target) {
    
	
	int left = 0;
	int right = nums.length - 1;
	int mid = 0;
	
	//check the = condition
	while(left <= right) {
		mid = (right - left) / 2 + left;
		if(nums[mid] == target) {
			return mid;
		}

		if(nums[left] <= nums[mid]) {
			if(target >= nums[left] && target < nums[mid]) {
				right = mid - 1;
			} else {
				left = mid + 1;
			}
		} else {
			if(target > nums[mid] && target <= nums[right]) {
				left = mid + 1;	
			} else {
				right = mid - 1;
			}
		}
	}

	return -1;
}
}
