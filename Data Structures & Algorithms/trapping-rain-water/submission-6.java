class Solution {

/*
I'm thinking of using two pointers,  and Moving them until they reach each other. First we use a main loop. and each time we compare values of indexes. We choose the smallest one. By doing that we are sure that the other side is able to keep the water.
And so aside the pointers, i'm gonna use two max record value, to save the heighest left side and right. And each time i'm able to check if the current value is considered as a side, because it's a new record or some trap water.

at the end I just return the total amount of water trapped.


time: O(n) we are running through the input of length n, once.
space: O(1) we are using no additionnal space, only primitive variables

*/



/*

       0  2  0  3  1  0  1  3  2  1
                   LR
       
maxLeft=3
maxRight=3
waterAmount=9
*/


public int trap(int[] height) {
    	int waterAmount = 0;

	int left = 0;
	int right = height.length - 1;

	int maxLeft = 0;
	int maxRight = 0;


	while(left <= right) {
		if(height[left] < height[right]) {
			if(height[left] >= maxLeft) {
				maxLeft = height[left];
			} else {
				waterAmount += maxLeft - height[left];
			}
			left++;
		} else {
			if(height[right] >= maxRight) {
				maxRight = height[right];
			} else {
				waterAmount += maxRight - height[right];
			}
			right--;
		}
	}
	
	return waterAmount;
}
}