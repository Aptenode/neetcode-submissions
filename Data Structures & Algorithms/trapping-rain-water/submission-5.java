class Solution {

//time: O(n) where n is the input's length, i'm going to run through all the value with two pointer only on time
//space: O(1) where i'm going to use only basic variable
public int trap(int[] height) {
	if(height.length < 3) {
		return 0;
	}
	int water=0;
	int left = 0;
	int maxLeft = 0;
	int right = height.length - 1;
	int maxRight = 0;


	//[0,2,0,3,1,0,1,3,2,1]
	//       LR
	// 0 1 2 3 4 5 6 7 8 9
	//water=9
	//maxLeft = 2
	//maxRight = 3
	
	while(left < right) {
		
		if(height[left] >= height[right]) {
			//handling the right side
			if (height[right] >= maxRight) {
				maxRight = height[right];
			} else {
				water += maxRight - height[right];
			}
			right--;
		} else {
			//handling the left side
			if (height[left] >= maxLeft) {
				maxLeft = height[left];
			} else {
				water += maxLeft - height[left];
			}
			left++;
		}


	}
	return water;
}
}