class Solution {

/*
I'm thinking of using dichotomic search, with binary search. For that i'm going to use 3 pointers. A main loop and based on the mid pointer i'm gonna move the right and the left to find the smallest value.


time: O(log n), where n is the number of element of the input.
space: O(1) we are only using pritimive variable.

*/


/*
        3  4  5  6  1  2
                    LR 
        0  1  2  3  4  5  6
 

*/

public int findMin(int[] nums) {
 
	int left = 0;
	int right = nums.length - 1;
	int mid = left;


	while(left < right) {
		mid = (right - left) / 2 + left;

		if(nums[mid] > nums[right]) {
			left = mid + 1;
		} else {
			right = mid;
		}
	}
	
   	return nums[left];
}
}