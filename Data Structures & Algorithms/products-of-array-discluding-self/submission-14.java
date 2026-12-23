class Solution {


/*

I'm thinking of using pointers and a secondary array. To solve it in O(n) complexity without the division operator, I need to do a round trip on the value. I'm going to use a pointer that is going to be in advance of one, that the way to skip to compute the current value.

time: O(n) where n is the number of element of the input, and so i'm going to do two passes, one for compute the values on the left and another to compute values of the right.
space: O(n) i'm going to use an array of the size of the input to store the computes.

*/


/*
1  2  4  6
   ^
1  24  12  8

0 1 2 3
postfix=24

*/


public int[] productExceptSelf(int[] nums) {
	int[] result = new int[nums.length];

	result[0] = 1;

	for(int i = 1; i < nums.length; i++) {
		result[i] = result[i - 1] * nums[i -1];
	}

	int postFix = 1;
	for(int i = nums.length - 1; i >= 0; i--) {
		result[i] = postFix * result[i];
		postFix = nums[i] * postFix;
	}

    return result;
}
}  
