class Solution {


/*     
    time: O(n)
    space: O(1)



0,2,0,3,1,0,1,3,2,1
            L R

maxLeft = 3;
maxRight = 2;

water=2
*/

public int trap(int[] height) {
   	if(height.length < 3) {
		return 0;
	}

	int water = 0;
	int maxLeft = 0;
	int maxRight = 0;
	int left = 0;
	int right = height.length - 1;
	
	while(left < right) {
		if(height[left] <= height[right]) {
			if(height[left] >= maxLeft) {
				maxLeft = height[left];
			} else {
				water += maxLeft - height[left];
			}
			left++;
		} else {
			if(height[right] >= maxRight) {
				maxRight = height[right];
			} else {
				water += maxRight - height[right];
			}
			right--;
		}
	}
	
	return water;
}
}
