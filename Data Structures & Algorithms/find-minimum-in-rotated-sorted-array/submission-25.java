class Solution {

/*
I'm thinking instantly to dichotomic searc, i'm gonna use 3 pointers, left set at the left of the array, mid set a at the middle, and right set a the right of the array. With a main loop i'm gonna repeat the operations while left < right and so I just need to check if nums[mid] > nums[right] meaning we have to check on the right chunck and so move the left pointer to mid + 1. Else we have to move right to mid location.

time: O(log n) where n is the number of element, of the array. We are going to run through the half part of the array only.
space: O(1) we are only using primitive variable so it's fixe.

*/



/*

       3  4  5  6  1  2

       4  5  0  1  2  3
          M  LR        
       0  1  2  3  4  5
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